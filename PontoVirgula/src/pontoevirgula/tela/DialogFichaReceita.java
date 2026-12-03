package pontoevirgula.tela;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.*;
import static pontoevirgula.tela.EstiloCafe.*;

public class DialogFichaReceita extends JDialog {
    private final GerenciadorIngredientes gerenciador;
    private final FichaReceita original;
    private FichaReceita resultado;
    private final FichaReceita rascunho=new FichaReceita(0);
    private final JTextField id=campo(), quantidadeUtilizada=campo();
    private final JComboBox<Ingrediente> ingredientes=combo(new Ingrediente[0]);
    private final JLabel unidade=label("—"), total=titulo("R$ 0,00");
    private final DefaultTableModel modelo=modelo("Ingrediente","Quantidade","Custo unitário","Custo do item");
    private final JTable tabela=tabela(modelo);

    public DialogFichaReceita(Window owner, GerenciadorIngredientes gerenciador, String nomeProduto, VariacaoProduto variacao){
        super(owner,"Ficha de receita",ModalityType.APPLICATION_MODAL); this.gerenciador=gerenciador; original=variacao.getFichaReceita();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); JPanel p=painel(new BorderLayout(14,14)); p.setBorder(BorderFactory.createEmptyBorder(24,28,24,28));
        p.add(cabecalho("Ficha de receita",nomeProduto+" • "+variacao.getTamanho()+" • "+quantidade(variacao.getQuantidadePorcao())+" "+variacao.getUnidadeMedida()),BorderLayout.NORTH);
        if(original!=null){id.setText(String.valueOf(original.getIdFichaReceita())); id.setEditable(false); for(ItemFichaReceita item:original.getItens()) rascunho.adicionarItem(new ItemFichaReceita(item.getIngrediente(),item.getQuantidadeUtilizada()));}
        else {id.setText(String.valueOf(variacao.getIdVariacao()));}
        ingredientes.setRenderer(new DefaultListCellRenderer(){ @Override public Component getListCellRendererComponent(JList<?> list,Object value,int index,boolean selected,boolean focus){super.getListCellRendererComponent(list,value,index,selected,focus); if(value instanceof Ingrediente i) setText(i.getNome()+" ("+i.getUnidadeMedida()+")"); return this;} });
        ingredientes.addActionListener(e->atualizarUnidade()); carregarIngredientes();
        JPanel centro=painel(new BorderLayout(10,12)); JPanel form=painel(new GridBagLayout()); linha(form,0,"ID da ficha",id); linha(form,1,"Ingrediente",ingredientes); linha(form,2,"Quantidade utilizada",quantidadeUtilizada); linha(form,3,"Unidade do ingrediente",unidade);
        JButton novo=botao("+ Novo ingrediente",false), adicionar=botao("Adicionar / atualizar item",true), remover=botao("Remover item",false);
        JPanel entrada=painel(new BorderLayout(8,8)); entrada.add(form); entrada.add(acoes(novo,adicionar,remover),BorderLayout.SOUTH); centro.add(entrada,BorderLayout.NORTH); centro.add(scroll(tabela)); p.add(centro);
        JPanel rodape=painel(new BorderLayout()); JPanel custos=painel(new FlowLayout(FlowLayout.LEFT,8,0)); custos.add(label("Custo total da receita:")); custos.add(total); rodape.add(custos,BorderLayout.WEST);
        JButton cancelar=botao("Cancelar",false), salvar=botao("Salvar receita",true); rodape.add(acoes(cancelar,salvar),BorderLayout.EAST); p.add(rodape,BorderLayout.SOUTH);
        novo.addActionListener(e->{ DialogIngrediente d=new DialogIngrediente(this,gerenciador,null); d.setVisible(true); carregarIngredientes(); if(d.getResultado()!=null) ingredientes.setSelectedItem(d.getResultado()); });
        adicionar.addActionListener(e->adicionarItem()); remover.addActionListener(e->{int r=linhaSelecionada(tabela); if(r<0) erro(this,"Selecione um item."); else {rascunho.getItens().remove(r); atualizarTabela();}});
        tabela.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()){int r=linhaSelecionada(tabela); if(r>=0 && r<rascunho.getItens().size()){ItemFichaReceita item=rascunho.getItens().get(r); ingredientes.setSelectedItem(item.getIngrediente()); quantidadeUtilizada.setText(String.valueOf(item.getQuantidadeUtilizada()));}}});
        cancelar.addActionListener(e->dispose()); salvar.addActionListener(e->salvar()); setContentPane(p); atualizarTabela(); pack(); setSize(Math.max(800,getWidth()),Math.max(590,getHeight())); setLocationRelativeTo(owner);
    }
    private void carregarIngredientes(){ Ingrediente anterior=(Ingrediente)ingredientes.getSelectedItem(); ingredientes.removeAllItems(); for(Ingrediente i:gerenciador.listarTodos()) ingredientes.addItem(i); if(anterior!=null) ingredientes.setSelectedItem(anterior); atualizarUnidade(); }
    private void atualizarUnidade(){Ingrediente i=(Ingrediente)ingredientes.getSelectedItem(); unidade.setText(i==null?"—":i.getUnidadeMedida()+" • "+custoUnitario(i.getCustoUnitario())+" por "+i.getUnidadeMedida());}
    private void adicionarItem(){
        Ingrediente i=(Ingrediente)ingredientes.getSelectedItem(); if(i==null){erro(this,"Cadastre ou selecione um ingrediente.");return;}
        try{ double q=numero(quantidadeUtilizada.getText()); if(q<=0||!Double.isFinite(q*i.getCustoUnitario())){erro(this,"A quantidade deve ser positiva e o custo válido.");return;}
            // Cada ingrediente aparece uma vez na receita; repetir atualiza sua quantidade.
            for(ItemFichaReceita item:rascunho.getItens()) if(item.getIngrediente().getIdIngrediente()==i.getIdIngrediente()){item.setQuantidadeUtilizada(q); atualizarTabela(); quantidadeUtilizada.setText(""); return;}
            rascunho.adicionarItem(new ItemFichaReceita(i,q)); atualizarTabela(); quantidadeUtilizada.setText("");
        }catch(NumberFormatException e){erro(this,"Informe uma quantidade numérica válida.");}
    }
    private void atualizarTabela(){ modelo.setRowCount(0); for(ItemFichaReceita item:rascunho.getItens()){Ingrediente i=item.getIngrediente(); modelo.addRow(new Object[]{i.getNome(),quantidade(item.getQuantidadeUtilizada())+" "+i.getUnidadeMedida(),custoUnitario(i.getCustoUnitario()),moeda(item.calcularCustoIngredienteUtilizado())});} total.setText(moeda(rascunho.calcularCustoReceita())); }
    private void salvar(){try{int codigo=Integer.parseInt(id.getText().trim()); if(codigo<=0||rascunho.getItens().isEmpty()||!Double.isFinite(rascunho.calcularCustoReceita())){erro(this,"Informe ID positivo e pelo menos um ingrediente com custo válido.");return;} rascunho.setIdFichaReceita(codigo); resultado=rascunho; dispose();}catch(NumberFormatException e){erro(this,"Informe um ID inteiro válido.");}}
    public FichaReceita getFichaReceita(){return resultado;}
}
