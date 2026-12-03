package pontoevirgula.tela;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.*;
import static pontoevirgula.tela.EstiloCafe.*;

public class PainelReceitas extends JPanel {
    private final GerenciadorProdutos produtos;
    private final GerenciadorIngredientes ingredientes;
    private final DefaultTableModel modelo=modelo("Código","Produto","Variação","Porção","Ficha","Custo de produção");
    private final JTable tabela=tabela(modelo);
    private final ArrayList<ProdutoCafeteria> donos=new ArrayList<>();
    private final ArrayList<VariacaoProduto> variacoes=new ArrayList<>();
    public PainelReceitas(GerenciadorProdutos produtos,GerenciadorIngredientes ingredientes){
        this.produtos=produtos;this.ingredientes=ingredientes;setLayout(new BorderLayout()); JPanel p=pagina();add(p);
        p.add(cabecalho("Fichas de receitas","Monte uma receita para cada variação cadastrada no cardápio."),BorderLayout.NORTH);p.add(scroll(tabela));
        JButton abrir=botao("Criar / editar receita",true);p.add(acoes(abrir),BorderLayout.SOUTH);abrir.addActionListener(e->abrir());
        tabela.addMouseListener(new java.awt.event.MouseAdapter(){@Override public void mouseClicked(java.awt.event.MouseEvent e){if(e.getClickCount()==2)abrir();}});atualizarTabela();
    }
    public void atualizarTabela(){modelo.setRowCount(0);donos.clear();variacoes.clear();for(Produto p:produtos.listarTodos())if(p instanceof ProdutoCafeteria cafe)for(VariacaoProduto v:cafe.getVariacoes()){
        donos.add(cafe);variacoes.add(v);FichaReceita f=v.getFichaReceita();modelo.addRow(new Object[]{cafe.getCodigo(),cafe.getNome(),v.getTamanho(),quantidade(v.getQuantidadePorcao())+" "+v.getUnidadeMedida(),f==null?"Pendente":"#"+f.getIdFichaReceita(),f==null?"—":moeda(f.calcularCustoReceita())});}}
    private void abrir(){int r=linhaSelecionada(tabela);if(r<0){erro(this,"Selecione uma variação. Se a lista estiver vazia, cadastre um produto da cafeteria primeiro.");return;}
        VariacaoProduto v=variacoes.get(r);DialogFichaReceita d=new DialogFichaReceita(SwingUtilities.getWindowAncestor(this),ingredientes,donos.get(r).getNome(),v);d.setVisible(true);if(d.getFichaReceita()!=null)v.setFichaReceita(d.getFichaReceita());atualizarTabela();}
}
