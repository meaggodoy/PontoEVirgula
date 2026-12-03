package pontoevirgula.tela;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.*;
import static pontoevirgula.tela.EstiloCafe.*;

public class PainelIngredientes extends JPanel {
    private final GerenciadorIngredientes gerenciador;
    private final DefaultTableModel modelo=modelo("Código","Nome","Unidade","Custo unitário","Estoque");
    private final JTable tabela=tabela(modelo);
    private final JTextField busca=campo();
    private final ArrayList<Ingrediente> exibidos=new ArrayList<>();
    public PainelIngredientes(GerenciadorIngredientes gerenciador){
        this.gerenciador=gerenciador; setLayout(new BorderLayout()); JPanel p=pagina(); add(p,BorderLayout.CENTER);
        JButton novo=botao("+ Novo ingrediente",true), editar=botao("Editar ingrediente",true), buscar=botao("Buscar",true);
        JPanel topo=painel(new BorderLayout(10,18)); JPanel titulo=painel(new BorderLayout()); titulo.add(cabecalho("Ingredientes","Gerencie os insumos utilizados nas receitas da cafeteria.")); titulo.add(acoes(novo),BorderLayout.EAST); topo.add(titulo,BorderLayout.NORTH);
        JPanel pesquisa=painel(new BorderLayout(10,0)); busca.setToolTipText("Buscar por nome ou ID"); pesquisa.add(busca); pesquisa.add(buscar,BorderLayout.EAST); topo.add(pesquisa,BorderLayout.SOUTH);
        p.add(topo,BorderLayout.NORTH); p.add(scroll(tabela)); p.add(acoes(editar),BorderLayout.SOUTH);
        novo.addActionListener(e->abrir(null)); editar.addActionListener(e->{int r=linhaSelecionada(tabela); if(r<0) erro(this,"Selecione um ingrediente."); else abrir(exibidos.get(r));});
        buscar.addActionListener(e->atualizarTabela()); observar(busca,this::atualizarTabela); atualizarTabela();
    }
    private void abrir(Ingrediente i){ DialogIngrediente d=new DialogIngrediente(SwingUtilities.getWindowAncestor(this),gerenciador,i); d.setVisible(true); atualizarTabela(); }
    public void atualizarTabela(){
        modelo.setRowCount(0); exibidos.clear(); String q=busca.getText().trim().toLowerCase(BR);
        for(Ingrediente i:gerenciador.listarTodos()) if(String.valueOf(i.getIdIngrediente()).contains(q)||i.getNome().toLowerCase(BR).contains(q)){
            exibidos.add(i); modelo.addRow(new Object[]{i.getIdIngrediente(),i.getNome(),i.getUnidadeMedida(),custoUnitario(i.getCustoUnitario()),quantidade(i.getQuantidadeEstoque())+" "+i.getUnidadeMedida()});
        }
    }
}
