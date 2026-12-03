package pontoevirgula.tela;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.*;

/** Consulta das vendas finalizadas durante a execução do sistema. */
public class PainelHistoricoVendas extends JPanel {
    private final GerenciadorVendas gerenciador;
    private final ArrayList<Venda> linhas=new ArrayList<>();
    private final DefaultTableModel modelo=EstiloCafe.modelo("Venda", "Data e horário", "Pagamento", "Unidades", "Total");
    private final DefaultTableModel detalhes=EstiloCafe.modelo("Produto", "Variação", "Qtd.", "Unitário", "Subtotal");
    private final JTable tabela=EstiloCafe.tabela(modelo);
    private final JTable tblDetalhes=EstiloCafe.tabela(detalhes);
    private final JLabel lblResumo=EstiloCafe.label("");
    private final JLabel lblDetalhes=EstiloCafe.label("Selecione uma venda para consultar seus itens.");
    private static final DateTimeFormatter DATA=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public PainelHistoricoVendas(GerenciadorVendas gerenciador) {
        this.gerenciador=gerenciador;
        setLayout(new BorderLayout(0,8)); setBackground(EstiloCafe.FUNDO);
        setBorder(BorderFactory.createEmptyBorder(10,0,0,0));
        JPanel topo=EstiloCafe.painel(new BorderLayout(10,0));
        topo.add(lblResumo,BorderLayout.CENTER);
        JButton atualizar=EstiloCafe.botao("Atualizar",false); atualizar.addActionListener(e->atualizarTabela()); topo.add(atualizar,BorderLayout.EAST);
        add(topo,BorderLayout.NORTH);
        JPanel inferior=EstiloCafe.painel(new BorderLayout(0,5)); inferior.add(lblDetalhes,BorderLayout.NORTH); inferior.add(EstiloCafe.scroll(tblDetalhes),BorderLayout.CENTER);
        JScrollPane superior=EstiloCafe.scroll(tabela);
        JSplitPane divisor=new JSplitPane(JSplitPane.VERTICAL_SPLIT,superior,inferior); divisor.setResizeWeight(0.55); divisor.setBorder(null); divisor.setContinuousLayout(true);
        superior.setMinimumSize(new Dimension(0,95)); inferior.setMinimumSize(new Dimension(0,95));
        add(divisor,BorderLayout.CENTER);
        tabela.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting())atualizarDetalhes();});
        atualizarTabela();
    }
    public void atualizarTabela() {
        tabela.clearSelection(); detalhes.setRowCount(0); modelo.setRowCount(0); linhas.clear();
        linhas.addAll(gerenciador.listarVendas()); Collections.reverse(linhas);
        double total=0;
        for(Venda v:linhas) {
            long unidades=0;
            for(ItemVenda i:v.getItens()) unidades+=i.getQuantidade();
            total+=v.calcularTotal();
            modelo.addRow(new Object[]{v.getIdVenda(),v.getDataHora()==null?"—":v.getDataHora().format(DATA),nomePagamento(v.getFormaPagamento()),unidades,EstiloCafe.moeda(v.calcularTotal())});
        }
        lblResumo.setText(linhas.size()+" venda(s) finalizada(s) nesta sessão  |  Total: "+EstiloCafe.moeda(total));
        lblDetalhes.setText("Selecione uma venda para consultar seus itens.");
        if(!linhas.isEmpty())tabela.setRowSelectionInterval(0,0);
    }
    private void atualizarDetalhes() {
        detalhes.setRowCount(0);
        int r=EstiloCafe.linhaSelecionada(tabela);
        if(r<0 || r>=linhas.size()) {lblDetalhes.setText("Selecione uma venda para consultar seus itens.");return;}
        Venda v=linhas.get(r); lblDetalhes.setText("Itens da venda nº "+v.getIdVenda()+" — "+EstiloCafe.moeda(v.calcularTotal()));
        for(ItemVenda i:v.getItens()) detalhes.addRow(new Object[]{i.getProduto().getNome(),i.getVariacao()==null?"—":i.getVariacao().getTamanho(),i.getQuantidade(),EstiloCafe.moeda(i.getPrecoUnitario()),EstiloCafe.moeda(i.calcularSubtotal())});
    }
    static String nomePagamento(FormaPagamento p) {
        if(p==null)return "—";
        switch(p) {
            case PIX: return "Pix";
            case DINHEIRO: return "Dinheiro";
            case CREDITO: return "Cartão de crédito";
            case DEBITO: return "Cartão de débito";
            default: return p.name();
        }
    }
}
