package pontoevirgula.tela;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.*;
import static pontoevirgula.tela.EstiloCafe.*;

public class PainelCadastroProdutoCafe extends JPanel {
    private final GerenciadorProdutos gerenciador;
    private final PainelCafeteria painelCafeteria;
    private final ProdutoCafeteria cafeEdicao;
    private final ArrayList<VariacaoProduto> variacoes=new ArrayList<>();
    private final JTextField txtCodigo=campo(), txtNomeProduto=campo(), txtSubCategoria=campo(), txtPreco=campo();
    private final JComboBox<String> cmbCategoria=combo(new String[]{"Selecione","Bebida","Alimento"});
    private final DefaultTableModel modelo=modelo("ID","Variação","Porção","Ajuste","Preço final","Receita");
    private final JTable tblVariacoes=tabela(modelo);

    public PainelCadastroProdutoCafe(GerenciadorProdutos gerenciador,PainelCafeteria painelCafeteria){this(gerenciador,painelCafeteria,null);}
    public PainelCadastroProdutoCafe(GerenciadorProdutos gerenciador,PainelCafeteria painelCafeteria,ProdutoCafeteria cafeEdicao){
        this.gerenciador=gerenciador; this.painelCafeteria=painelCafeteria; this.cafeEdicao=cafeEdicao;
        setLayout(new BorderLayout()); JPanel p=pagina(); add(p,BorderLayout.CENTER);
        p.add(cabecalho(cafeEdicao==null?"Cadastrar produto da cafeteria":"Editar produto da cafeteria","Registre as informações do cardápio, variações e receitas."),BorderLayout.NORTH);
        JPanel centro=painel(new BorderLayout(22,12)); JPanel esquerda=painel(new BorderLayout()); JPanel form=painel(new GridBagLayout());
        linha(form,0,"Código",txtCodigo); linha(form,1,"Nome",txtNomeProduto); linha(form,2,"Categoria",cmbCategoria); linha(form,3,"Subcategoria",txtSubCategoria); linha(form,4,"Preço base (R$)",txtPreco);
        txtCodigo.setToolTipText("Ex.: CAF001"); txtNomeProduto.setToolTipText("Ex.: Cappuccino"); txtSubCategoria.setToolTipText("Ex.: Cafés"); txtPreco.setToolTipText("Ex.: 12,00");
        esquerda.add(form,BorderLayout.NORTH); esquerda.setPreferredSize(new Dimension(310,340)); centro.add(esquerda,BorderLayout.WEST);
        JPanel direita=painel(new BorderLayout(8,12)); direita.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDA),BorderFactory.createEmptyBorder(12,12,12,12)));
        JPanel topo=painel(new BorderLayout()); JLabel titulo=titulo("Variações"); titulo.setFont(new Font("Georgia",Font.BOLD,21)); topo.add(titulo,BorderLayout.WEST);
        JButton adicionar=botao("+ Adicionar variação",true), editar=botao("Editar",false), remover=botao("Remover",false), receita=botao("Ficha de receita",true);
        topo.add(acoes(adicionar),BorderLayout.EAST); direita.add(topo,BorderLayout.NORTH); direita.add(scroll(tblVariacoes)); direita.add(acoes(editar,remover,receita),BorderLayout.SOUTH);
        tblVariacoes.getColumnModel().getColumn(0).setPreferredWidth(35); tblVariacoes.getColumnModel().getColumn(1).setPreferredWidth(85); tblVariacoes.getColumnModel().getColumn(2).setPreferredWidth(70);
        centro.add(direita,BorderLayout.CENTER); p.add(centro);
        JButton voltar=botao("Voltar",false), limpar=botao(cafeEdicao==null?"Limpar":"Restaurar",false), salvar=botao(cafeEdicao==null?"Salvar produto":"Salvar alterações",true);
        JPanel rodape=painel(new BorderLayout()); JPanel esquerdaRodape=painel(new FlowLayout(FlowLayout.LEFT,0,0)); esquerdaRodape.add(voltar); rodape.add(esquerdaRodape,BorderLayout.WEST); rodape.add(acoes(limpar,salvar),BorderLayout.EAST); p.add(rodape,BorderLayout.SOUTH);
        adicionar.addActionListener(e->abrirVariacao(-1)); editar.addActionListener(e->{int r=selecionar();if(r>=0)abrirVariacao(r);}); remover.addActionListener(e->removerVariacao()); receita.addActionListener(e->abrirReceita());
        tblVariacoes.addMouseListener(new java.awt.event.MouseAdapter(){@Override public void mouseClicked(java.awt.event.MouseEvent e){if(e.getClickCount()==2){int r=selecionar();if(r>=0)abrirVariacao(r);}}});
        voltar.addActionListener(e->{if(confirmar(this,"Voltar sem salvar as alterações do produto?")) painelCafeteria.voltarListagem();});
        limpar.addActionListener(e->{if(confirmar(this,"Descartar as alterações do formulário?")) restaurar();}); salvar.addActionListener(e->salvar());
        observar(txtPreco,this::atualizarTabela); restaurar();
    }
    private void restaurar(){
        variacoes.clear();
        if(cafeEdicao==null){txtCodigo.setText("");txtNomeProduto.setText("");cmbCategoria.setSelectedIndex(0);txtSubCategoria.setText("");txtPreco.setText("");}
        else{
            txtCodigo.setText(cafeEdicao.getCodigo()); txtCodigo.setEditable(false); txtNomeProduto.setText(cafeEdicao.getNome());
            String cat=cafeEdicao.getCategoria(); if("Bebida".equalsIgnoreCase(cat)||"Bebidas".equalsIgnoreCase(cat))cmbCategoria.setSelectedIndex(1); else if("Alimento".equalsIgnoreCase(cat)||"Alimentos".equalsIgnoreCase(cat))cmbCategoria.setSelectedIndex(2); else cmbCategoria.setSelectedIndex(0);
            txtSubCategoria.setText(cafeEdicao.getSubCategoria()); txtPreco.setText(String.valueOf(cafeEdicao.getPreco()));
            for(VariacaoProduto v:cafeEdicao.getVariacoes()){
                VariacaoProduto copia=new VariacaoProduto(v.getIdVariacao(),v.getTamanho(),v.getQuantidadePorcao(),v.getUnidadeMedida(),v.getAjustePreco());
                // A receita existente é apenas referenciada. O editor cria outra ficha, sem alterar a original.
                copia.setFichaReceita(v.getFichaReceita()); variacoes.add(copia);
            }
        } atualizarTabela();
    }
    private void atualizarTabela(){
        double base=Double.NaN; try{base=numero(txtPreco.getText());}catch(NumberFormatException ignored){}
        modelo.setRowCount(0);
        for(VariacaoProduto v:variacoes){double finalPreco=v.calcularPrecoFinal(base); FichaReceita f=v.getFichaReceita();
            modelo.addRow(new Object[]{v.getIdVariacao(),v.getTamanho(),quantidade(v.getQuantidadePorcao())+" "+v.getUnidadeMedida(),moeda(v.getAjustePreco()),base>0&&Double.isFinite(finalPreco)&&finalPreco>0?moeda(finalPreco):"Inválido",f==null?"Pendente":moeda(f.calcularCustoReceita())});
        }
    }
    private int selecionar(){int r=linhaSelecionada(tblVariacoes); if(r<0)erro(this,"Selecione uma variação na tabela."); return r;}
    private void abrirVariacao(int linha){
        double base; try{base=numero(txtPreco.getText());if(base<=0)throw new NumberFormatException();}catch(NumberFormatException e){erro(this,"Informe um preço base positivo antes de adicionar ou editar variações.");return;}
        Window w=SwingUtilities.getWindowAncestor(this); Frame frame=w instanceof Frame?(Frame)w:null;
        DialogVariacaoProduto d=new DialogVariacaoProduto(frame,true,base,linha<0?null:variacoes.get(linha));d.setLocationRelativeTo(this);d.setVisible(true);
        VariacaoProduto v=d.getVariacao();if(v==null)return;
        for(int i=0;i<variacoes.size();i++)if(i!=linha&&variacoes.get(i).getIdVariacao()==v.getIdVariacao()){erro(this,"Já existe uma variação com esse ID neste produto.");return;}
        if(linha<0)variacoes.add(v);else variacoes.set(linha,v);atualizarTabela();
    }
    private void removerVariacao(){int r=selecionar();if(r>=0&&confirmar(this,"Remover esta variação e sua associação com a receita?")){variacoes.remove(r);atualizarTabela();}}
    private void abrirReceita(){int r=selecionar();if(r<0)return; VariacaoProduto v=variacoes.get(r);String nome=txtNomeProduto.getText().trim();
        DialogFichaReceita d=new DialogFichaReceita(SwingUtilities.getWindowAncestor(this),painelCafeteria.getGerenciadorIngredientes(),nome.isEmpty()?"Produto em cadastro":nome,v);d.setVisible(true);
        if(d.getFichaReceita()!=null)v.setFichaReceita(d.getFichaReceita());atualizarTabela();
    }
    private void salvar(){
        String codigo=txtCodigo.getText().trim(), nome=txtNomeProduto.getText().trim(), sub=txtSubCategoria.getText().trim();
        double preco;try{preco=numero(txtPreco.getText());}catch(NumberFormatException e){erro(this,"Informe um preço válido.");return;}
        if(codigo.isEmpty()||nome.isEmpty()||cmbCategoria.getSelectedIndex()==0||preco<=0){erro(this,"Preencha código, nome, categoria e preço positivo.");return;}
        if(variacoes.isEmpty()){erro(this,"Adicione pelo menos uma variação (use Único para porção única).");return;}
        for(VariacaoProduto v:variacoes){double valor=v.calcularPrecoFinal(preco);if(!Double.isFinite(valor)||valor<=0){erro(this,"O preço final de todas as variações deve ser positivo.");return;}}
        String cat=(String)cmbCategoria.getSelectedItem();
        if(cafeEdicao==null){ProdutoCafeteria novo=new ProdutoCafeteria(codigo,nome,preco,cat,sub); for(VariacaoProduto v:variacoes)novo.adicionarVariacao(v);
            if(!gerenciador.adicionarProduto(novo)){erro(this,"Já existe um produto cadastrado com esse código.");return;}}
        else{cafeEdicao.setNome(nome);cafeEdicao.setPreco(preco);cafeEdicao.setCategoria(cat);cafeEdicao.setSubCategoria(sub);cafeEdicao.getVariacoes().clear(); for(VariacaoProduto v:variacoes)cafeEdicao.adicionarVariacao(v);}
        JOptionPane.showMessageDialog(this,cafeEdicao==null?"Produto cadastrado com sucesso!":"Produto atualizado com sucesso!"); painelCafeteria.voltarListagem();
    }
}
