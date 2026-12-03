package pontoevirgula.tela;

import java.awt.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.*;

/** PDV: usa os mesmos produtos e estoques da TelaPrincipal. */
public class PainelVendas extends JPanel {
    private final GerenciadorProdutos gerenciador;
    private final GerenciadorVendas gerenciadorVendas;
    private Venda vendaAtual;
    private final JTextField txtBusca = EstiloCafe.campo();
    private final JComboBox<String> cmbTipo = EstiloCafe.combo(new String[]{"Todos", "Livros", "Cafeteria"});
    private final JComboBox<Produto> cmbProduto = EstiloCafe.combo(new Produto[0]);
    private final JComboBox<VariacaoProduto> cmbVariacao = EstiloCafe.combo(new VariacaoProduto[0]);
    private final JComboBox<FormaPagamento> cmbPagamento = EstiloCafe.combo(FormaPagamento.values());
    private final JSpinner spnQuantidade = new JSpinner(new SpinnerNumberModel(1, 1, 9999, 1));
    private final JLabel lblIdVenda = EstiloCafe.label("");
    private final JLabel lblPreco = EstiloCafe.label("Preço: —");
    private final JLabel lblTotal = EstiloCafe.titulo("R$ 0,00");
    private final JLabel lblInfo = EstiloCafe.label("Selecione um produto.");
    private final JButton btnAdicionar = EstiloCafe.botao("+ Adicionar", true);
    private final JButton btnRemover = EstiloCafe.botao("Remover item", false);
    private final JButton btnAlterar = EstiloCafe.botao("Alterar quantidade", false);
    private final JButton btnCancelar = EstiloCafe.botao("Cancelar venda", false);
    private final JButton btnFinalizar = EstiloCafe.botao("Finalizar venda", true);
    private final DefaultTableModel modelo = EstiloCafe.modelo("Código", "Produto", "Variação", "Qtd.", "Unitário", "Subtotal");
    private final JTable tblItens = EstiloCafe.tabela(modelo);
    private final PainelHistoricoVendas historico;
    private boolean atualizando;

    public PainelVendas(GerenciadorProdutos gerenciador, GerenciadorVendas gerenciadorVendas) {
        this.gerenciador = Objects.requireNonNull(gerenciador);
        this.gerenciadorVendas = Objects.requireNonNull(gerenciadorVendas);
        this.historico = new PainelHistoricoVendas(gerenciadorVendas);
        this.vendaAtual = gerenciadorVendas.criarVenda();
        montarInterface();
        configurarEventos();
        cmbPagamento.setSelectedIndex(-1);
        atualizarProdutos();
        atualizarCarrinho();
    }

    private void montarInterface() {
        setLayout(new BorderLayout(0, 12));
        setBackground(EstiloCafe.FUNDO);
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        add(EstiloCafe.cabecalho("Vendas", "Registre compras de livros e produtos da cafeteria."), BorderLayout.NORTH);
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        abas.setBackground(EstiloCafe.FUNDO);
        abas.setForeground(EstiloCafe.VINHO);
        JPanel pdv = EstiloCafe.painel(new BorderLayout(0, 10));
        pdv.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        JPanel topo = EstiloCafe.painel(new BorderLayout(0, 8));
        topo.add(lblIdVenda, BorderLayout.NORTH);
        JPanel form = EstiloCafe.painel(new GridBagLayout());
        form.setBackground(EstiloCafe.CAMPO);
        form.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(EstiloCafe.BORDA), BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        txtBusca.setToolTipText("Busque pelo nome ou código");
        cmbProduto.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> lista, Object valor, int i, boolean sel, boolean foco) {
                super.getListCellRendererComponent(lista, valor, i, sel, foco);
                if (valor instanceof Produto p) setText(p.getCodigo() + " - " + p.getNome());
                else setText("Selecione um produto");
                return this;
            }
        });
        cmbVariacao.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> lista, Object valor, int i, boolean sel, boolean foco) {
                super.getListCellRendererComponent(lista, valor, i, sel, foco);
                if (valor instanceof VariacaoProduto v) setText(v.getTamanho() + " (" + EstiloCafe.quantidade(v.getQuantidadePorcao()) + " " + v.getUnidadeMedida() + ")");
                else setText("Sem variação");
                return this;
            }
        });
        cmbPagamento.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> lista, Object valor, int i, boolean sel, boolean foco) {
                super.getListCellRendererComponent(lista, valor, i, sel, foco);
                setText(valor instanceof FormaPagamento f ? PainelHistoricoVendas.nomePagamento(f) : "Selecione o pagamento");
                return this;
            }
        });
        cmbProduto.setPreferredSize(new Dimension(260, 32));
        cmbVariacao.setPreferredSize(new Dimension(175, 32));
        spnQuantidade.setPreferredSize(new Dimension(70, 32));
        campo(form, 0, 0, "Tipo", cmbTipo, 0.15);
        campo(form, 1, 0, "Buscar por nome ou código", txtBusca, 0.85);
        campo(form, 0, 2, "Produto", cmbProduto, 0.6);
        campo(form, 1, 2, "Variação", cmbVariacao, 0.3);
        campo(form, 2, 2, "Quantidade", spnQuantidade, 0.1);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx=3; c.gridy=3; c.anchor=GridBagConstraints.SOUTH; c.insets=new Insets(2,4,5,0);
        form.add(btnAdicionar,c);
        c.gridx=0; c.gridy=4; c.gridwidth=4; c.fill=GridBagConstraints.HORIZONTAL; c.weightx=1; c.insets=new Insets(2,4,2,4);
        JPanel info = EstiloCafe.painel(new BorderLayout(8,0)); info.setOpaque(false);
        info.add(lblInfo,BorderLayout.CENTER); info.add(lblPreco,BorderLayout.EAST);
        form.add(info,c);
        topo.add(form,BorderLayout.CENTER); pdv.add(topo,BorderLayout.NORTH);
        JPanel carrinho = EstiloCafe.painel(new BorderLayout(0,5));
        carrinho.add(EstiloCafe.label("Itens da venda"),BorderLayout.NORTH);
        tblItens.setRowHeight(29); tblItens.setAutoCreateRowSorter(false);
        int[] larguras = {85,250,115,45,95,95};
        for(int i=0;i<larguras.length;i++) tblItens.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        JScrollPane scroll = EstiloCafe.scroll(tblItens); scroll.setPreferredSize(new Dimension(760,150));
        carrinho.add(scroll,BorderLayout.CENTER);
        carrinho.add(EstiloCafe.acoes(btnAlterar,btnRemover),BorderLayout.SOUTH);
        pdv.add(carrinho,BorderLayout.CENTER);
        JPanel rodape = EstiloCafe.painel(new BorderLayout(10,8));
        JPanel pagamento = EstiloCafe.painel(new FlowLayout(FlowLayout.LEFT,8,0));
        pagamento.add(EstiloCafe.label("Pagamento:")); cmbPagamento.setPreferredSize(new Dimension(185,34)); pagamento.add(cmbPagamento);
        rodape.add(pagamento,BorderLayout.WEST);
        JPanel total = EstiloCafe.painel(new FlowLayout(FlowLayout.RIGHT,8,0));
        total.add(EstiloCafe.label("Total:")); total.add(lblTotal); rodape.add(total,BorderLayout.EAST);
        btnFinalizar.setBackground(EstiloCafe.VINHO);
        rodape.add(EstiloCafe.acoes(btnCancelar,btnFinalizar),BorderLayout.SOUTH);
        pdv.add(rodape,BorderLayout.SOUTH);
        abas.addTab("Nova venda", pdv); abas.addTab("Histórico de vendas", historico);
        abas.addChangeListener(e -> {if(abas.getSelectedComponent()==historico) historico.atualizarTabela();});
        add(abas,BorderLayout.CENTER);
    }

    private void campo(JPanel p,int x,int y,String texto,JComponent comp,double peso) {
        GridBagConstraints c = new GridBagConstraints(); c.gridx=x; c.gridy=y; c.anchor=GridBagConstraints.WEST; c.insets=new Insets(2,4,2,4);
        if(y==0 && x==1)c.gridwidth=3;
        p.add(EstiloCafe.label(texto),c); c.gridy=y+1; c.fill=GridBagConstraints.HORIZONTAL; c.weightx=peso; c.insets=new Insets(2,4,5,4); p.add(comp,c);
    }

    private void configurarEventos() {
        EstiloCafe.observar(txtBusca,this::atualizarProdutos);
        cmbTipo.addActionListener(e -> atualizarProdutos());
        cmbProduto.addActionListener(e -> {if(!atualizando) atualizarVariacoes(null);});
        cmbVariacao.addActionListener(e -> {if(!atualizando) atualizarPreco();});
        btnAdicionar.addActionListener(e -> adicionarItem());
        btnRemover.addActionListener(e -> removerItem());
        btnAlterar.addActionListener(e -> alterarQuantidade());
        btnCancelar.addActionListener(e -> cancelarVenda());
        btnFinalizar.addActionListener(e -> finalizarVenda());
        tblItens.getSelectionModel().addListSelectionListener(e -> atualizarBotoes());
    }

    /** Chamar ao abrir a tela: preserva o carrinho e atualiza o catálogo. */
    public void atualizarProdutos() {
        Produto anterior = (Produto)cmbProduto.getSelectedItem();
        VariacaoProduto variacaoAnterior = (VariacaoProduto)cmbVariacao.getSelectedItem();
        String busca = txtBusca.getText().trim().toLowerCase(EstiloCafe.BR);
        String tipo = (String)cmbTipo.getSelectedItem();
        ArrayList<Produto> produtos = gerenciador.listarTodos();
        produtos.sort(Comparator.comparing(Produto::getNome,String.CASE_INSENSITIVE_ORDER));
        atualizando=true;
        try {
            cmbProduto.removeAllItems();
            for(Produto p:produtos) {
                if(p instanceof ProdutoLivro livro) {
                    if(!livro.getStatus() || "Cafeteria".equals(tipo)) continue;
                } else if(p instanceof ProdutoCafeteria) {
                    if("Livros".equals(tipo)) continue;
                } else continue;
                if(!p.getNome().toLowerCase(EstiloCafe.BR).contains(busca) && !p.getCodigo().toLowerCase(EstiloCafe.BR).contains(busca)) continue;
                cmbProduto.addItem(p);
            }
            for(int i=0;i<cmbProduto.getItemCount();i++) if(cmbProduto.getItemAt(i)==anterior) {cmbProduto.setSelectedIndex(i); break;}
        } finally {atualizando=false;}
        atualizarVariacoes(cmbProduto.getSelectedItem()==anterior?variacaoAnterior:null);
    }

    private void atualizarVariacoes(VariacaoProduto anterior) {
        atualizando=true;
        try {
            cmbVariacao.removeAllItems();
            if(cmbProduto.getSelectedItem() instanceof ProdutoCafeteria cafe) {
                for(VariacaoProduto v:cafe.getVariacoes()) cmbVariacao.addItem(v);
                for(int i=0;i<cmbVariacao.getItemCount();i++) if(cmbVariacao.getItemAt(i)==anterior) {cmbVariacao.setSelectedIndex(i);break;}
            }
            cmbVariacao.setEnabled(cmbProduto.getSelectedItem() instanceof ProdutoCafeteria && cmbVariacao.getItemCount()>0);
        } finally {atualizando=false;}
        atualizarPreco();
    }

    private void atualizarPreco() {
        Produto p=(Produto)cmbProduto.getSelectedItem();
        VariacaoProduto v=(VariacaoProduto)cmbVariacao.getSelectedItem();
        boolean disponivel=false;
        double preco=0;
        if(p instanceof ProdutoLivro livro) {
            preco=p.getPreco(); disponivel=livro.getStatus() && livro.getQuantidadeEstoque()>0;
            lblInfo.setText("Estoque: " + livro.getQuantidadeEstoque() + " un.");
        } else if(p instanceof ProdutoCafeteria) {
            disponivel=v!=null && v.getFichaReceita()!=null && !v.getFichaReceita().getItens().isEmpty();
            if(v!=null) preco=v.calcularPrecoFinal(p.getPreco());
            lblInfo.setText(disponivel?"Estoque de ingredientes validado ao finalizar.":"Variação sem receita cadastrada.");
        } else lblInfo.setText("Nenhum produto encontrado.");
        lblPreco.setText(p==null?"Preço: —":"Preço: "+EstiloCafe.moeda(preco));
        btnAdicionar.setEnabled(disponivel && Double.isFinite(preco) && preco>0);
    }

    private void adicionarItem() {
        try {
            spnQuantidade.commitEdit();
            Produto p=(Produto)cmbProduto.getSelectedItem();
            VariacaoProduto v=(VariacaoProduto)cmbVariacao.getSelectedItem();
            int qtd=((Number)spnQuantidade.getValue()).intValue();
            if(p==null || (p instanceof ProdutoCafeteria && (v==null || v.getFichaReceita()==null || v.getFichaReceita().getItens().isEmpty()))) throw new IllegalArgumentException("Selecione um produto com receita válida, quando aplicável.");
            conferirLivro(p,qtd,null);
            vendaAtual.adicionarItem(new ItemVenda(p,v,qtd));
            spnQuantidade.setValue(1); atualizarCarrinho();
        } catch(ParseException e) {EstiloCafe.erro(this,"Informe uma quantidade inteira entre 1 e 9999.");}
        catch(IllegalArgumentException | IllegalStateException e) {EstiloCafe.erro(this,e.getMessage());}
    }

    private void conferirLivro(Produto p,int qtd,ItemVenda ignorar) {
        if(p instanceof ProdutoLivro livro) {
            long total=qtd;
            for(ItemVenda i:vendaAtual.getItens()) if(i!=ignorar && i.getProduto()==p) total+=i.getQuantidade();
            if(!livro.getStatus() || total>livro.getQuantidadeEstoque()) throw new IllegalStateException("Estoque insuficiente ou livro inativo: "+p.getNome());
        }
    }

    private ItemVenda itemSelecionado() {
        int i=EstiloCafe.linhaSelecionada(tblItens);
        return i<0?null:vendaAtual.getItens().get(i);
    }
    private void removerItem() {
        ItemVenda item=itemSelecionado(); if(item==null)return;
        vendaAtual.removerItem(item); atualizarCarrinho();
    }
    private void alterarQuantidade() {
        ItemVenda item=itemSelecionado(); if(item==null)return;
        String valor=JOptionPane.showInputDialog(this,"Nova quantidade:",item.getQuantidade());
        if(valor==null)return;
        try {
            int qtd=Integer.parseInt(valor.trim());
            if(qtd<1 || qtd>9999)throw new IllegalArgumentException("Informe uma quantidade entre 1 e 9999.");
            conferirLivro(item.getProduto(),qtd,item);
            item.setQuantidade(qtd); atualizarCarrinho();
        } catch(IllegalArgumentException | IllegalStateException e) {EstiloCafe.erro(this,"Não foi possível alterar: "+e.getMessage());}
    }
    private void atualizarCarrinho() {
        modelo.setRowCount(0);
        for(ItemVenda i:vendaAtual.getItens()) modelo.addRow(new Object[]{i.getProduto().getCodigo(),i.getProduto().getNome(),i.getVariacao()==null?"—":i.getVariacao().getTamanho(),i.getQuantidade(),EstiloCafe.moeda(i.getPrecoUnitario()),EstiloCafe.moeda(i.calcularSubtotal())});
        lblIdVenda.setText(String.format("Venda nº %03d — Em andamento",vendaAtual.getIdVenda()));
        lblTotal.setText(EstiloCafe.moeda(vendaAtual.calcularTotal())); atualizarBotoes();
    }
    private void atualizarBotoes() {
        boolean selecionado=tblItens.getSelectedRow()>=0;
        btnRemover.setEnabled(selecionado); btnAlterar.setEnabled(selecionado);
        btnFinalizar.setEnabled(!vendaAtual.getItens().isEmpty());
        btnCancelar.setEnabled(!vendaAtual.getItens().isEmpty());
    }
    private void novaVenda() {
        vendaAtual=gerenciadorVendas.criarVenda(); cmbPagamento.setSelectedIndex(-1); spnQuantidade.setValue(1);
        atualizarCarrinho(); atualizarProdutos();
    }
    private void cancelarVenda() {
        if(!vendaAtual.getItens().isEmpty() && EstiloCafe.confirmar(this,"Cancelar a venda atual? Nenhum estoque será alterado.")) novaVenda();
    }
    private void finalizarVenda() {
        try {
            FormaPagamento pagamento=(FormaPagamento)cmbPagamento.getSelectedItem();
            if(pagamento==null)throw new IllegalArgumentException("Selecione a forma de pagamento.");
            // Não vender produtos que tenham sido removidos do cadastro enquanto o carrinho estava aberto.
            ArrayList<Produto> cadastrados=gerenciador.listarTodos();
            for(ItemVenda i:vendaAtual.getItens()) if(!cadastrados.contains(i.getProduto()))throw new IllegalStateException("Produto não está mais cadastrado: "+i.getProduto().getNome());
            vendaAtual.setFormaPagamento(pagamento);
            if(!EstiloCafe.confirmar(this,"Finalizar venda de "+EstiloCafe.moeda(vendaAtual.calcularTotal())+"?"))return;
            gerenciadorVendas.registrarVenda(vendaAtual);
        } catch(IllegalArgumentException | IllegalStateException | ArithmeticException e) {EstiloCafe.erro(this,e.getMessage());return;}
        int id=vendaAtual.getIdVenda(); double total=vendaAtual.calcularTotal();
        novaVenda(); historico.atualizarTabela();
        JOptionPane.showMessageDialog(this,"Venda nº "+id+" registrada!\nTotal: "+EstiloCafe.moeda(total),"Venda concluída",JOptionPane.INFORMATION_MESSAGE);
    }
}
