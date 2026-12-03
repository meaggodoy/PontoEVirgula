package pontoevirgula.tela;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Comparator;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import pontoevirgula.modelo.GerenciadorProdutos;
import pontoevirgula.modelo.GerenciadorIngredientes;
import pontoevirgula.modelo.Produto;
import pontoevirgula.modelo.ProdutoCafeteria;

public class PainelCafeteria extends javax.swing.JPanel {
    
    private final GerenciadorProdutos gerenciador;
    private final GerenciadorIngredientes gerenciadorIngredientes;

    public PainelCafeteria(GerenciadorProdutos gerenciador, GerenciadorIngredientes gerenciadorIngredientes) {
        initComponents();
        this.gerenciador = gerenciador;
        this.gerenciadorIngredientes = gerenciadorIngredientes;
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Todas as Categorias", "Bebida", "Alimento"}));
        cmbOrdenar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Ordenar por", "Código", "Nome do Produto", "Categoria", "Subcategoria"}));
        
        EstiloCafe.personalizarTabela(tblCafe);
        EstiloCafe.personalizarScroll(tblCafeScroll);
        
        jLabel2.setText("Gerencie os produtos, variações e receitas do cardápio.");
        cmbOrdenar.addActionListener(e -> buscarProdutosCafeteria());
        cmbCategoria.addActionListener(e -> buscarProdutosCafeteria());
        btnVariacoes.addActionListener(e -> btnEditarActionPerformed(e));
        buscarProdutosCafeteria();
    }

    public GerenciadorIngredientes getGerenciadorIngredientes() {
        return gerenciadorIngredientes;
    }

    public boolean prepararSaida() {
        if (pnlCafeteria.getParent() == this) return true;
        if (!EstiloCafe.confirmar(this, "Sair do formulário sem salvar as alterações do produto?")) return false;
        voltarListagem();
        return true;
    }

    private void atualizarTabela(ArrayList<Produto> produtos) {
        DefaultTableModel modelo = (DefaultTableModel) tblCafe.getModel();
        modelo.setRowCount(0);
        
        for (Produto produto : produtos) {
            if (produto instanceof ProdutoCafeteria cafe) {
                modelo.addRow(new Object[]{
                    cafe.getCodigo(),
                    cafe.getNome(),
                    EstiloCafe.moeda(cafe.getPreco()),
                    cafe.getCategoria(),
                    cafe.getSubCategoria(),
                    cafe.getVariacoes().size(),
                });
            }
        }
    }
    
    public void voltarListagem() {
        this.removeAll();
        this.setLayout(new BorderLayout());
        this.add(pnlCafeteria, BorderLayout.CENTER);

        buscarProdutosCafeteria();

        this.revalidate();
        this.repaint();
    }
    
    private void ordenarProdutosCafeteria(ArrayList<Produto> produtosCafeteria, String ordenar) {
        switch (ordenar) {
            case "Código":
                produtosCafeteria.sort(Comparator.comparing(Produto::getCodigo, String.CASE_INSENSITIVE_ORDER));
                break;
            case "Nome do Produto":
                produtosCafeteria.sort(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));
                break;
            case "Categoria":
                produtosCafeteria.sort(Comparator.comparing(p -> ((ProdutoCafeteria) p).getCategoria(), String.CASE_INSENSITIVE_ORDER));
                break;
            case "Subcategoria":
                produtosCafeteria.sort(Comparator.comparing(p -> ((ProdutoCafeteria) p).getSubCategoria(), String.CASE_INSENSITIVE_ORDER));
                break;
            default:
                break;
        }
    }
    
    private ArrayList<Produto> filtrarProdutosCafeteria(String busca, String categoria) {
        ArrayList<Produto> encontrados = new ArrayList<>();
        busca = busca.toLowerCase();

        for (Produto produto : gerenciador.listarTodos()) {
            if (produto instanceof ProdutoCafeteria produtoCafeteria) {

                boolean correspondeBusca =  produtoCafeteria.getCodigo().toLowerCase().contains(busca) || produtoCafeteria.getNome().toLowerCase().contains(busca);

                String cat = produtoCafeteria.getCategoria();
                boolean correspondeCategoria = "Todas as Categorias".equals(categoria)
                        || categoria.equalsIgnoreCase(cat) || (categoria + "s").equalsIgnoreCase(cat);
                if (correspondeBusca && correspondeCategoria) {
                    encontrados.add(produtoCafeteria);
                }
            }
        }

        return encontrados;
    }
    
    private void buscarProdutosCafeteria() {
        String busca = campoBuscaProdutoCafeteria.getText().trim();
        String ordenar = (String) cmbOrdenar.getSelectedItem();

        ArrayList<Produto> encontrados = filtrarProdutosCafeteria(busca, (String) cmbCategoria.getSelectedItem());

        ordenarProdutosCafeteria(encontrados, ordenar);

        atualizarTabela(encontrados);
    }
    
    private ProdutoCafeteria obterProdutoSelecionado() {
        int linha = tblCafe.getSelectedRow();
        
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto");
            return null;
        }
        
        String codigo = (String) tblCafe.getValueAt(linha, 0);
        
        for (Produto produto : gerenciador.buscarPorCodigo(codigo)) {
            if (produto instanceof ProdutoCafeteria produtoCafeteria && produtoCafeteria.getCodigo().equals(codigo)) {
                return produtoCafeteria;
            }
        }
        
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        pnlCafeteria = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        campoBuscaProdutoCafeteria = new javax.swing.JTextField();
        cmbCategoria = new javax.swing.JComboBox<>();
        cmbOrdenar = new javax.swing.JComboBox<>();
        btnNovoProduto = new javax.swing.JButton();
        tblCafeScroll = new javax.swing.JScrollPane();
        tblCafe = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        btnVariacoes = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();

        pnlCafeteria.setBackground(new java.awt.Color(248, 241, 234));
        pnlCafeteria.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 26)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(74, 36, 52));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pontoevirgula/img/icon/coffee-inicio.png"))); // NOI18N
        jLabel1.setText("Produtos da Cafeteria");
        jLabel1.setIconTextGap(12);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(80, 59, 61));
        jLabel2.setText("Confira, edite ou exclua os itens do cardápio.");

        campoBuscaProdutoCafeteria.setBackground(new java.awt.Color(255, 249, 245));
        campoBuscaProdutoCafeteria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        campoBuscaProdutoCafeteria.setForeground(new java.awt.Color(80, 59, 61));
        campoBuscaProdutoCafeteria.setToolTipText("Buscar por código ou produto..");
        campoBuscaProdutoCafeteria.setMinimumSize(new java.awt.Dimension(120, 40));
        campoBuscaProdutoCafeteria.setPreferredSize(new java.awt.Dimension(410, 40));

        cmbCategoria.setBackground(new java.awt.Color(255, 249, 245));
        cmbCategoria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbCategoria.setForeground(new java.awt.Color(80, 59, 61));
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos as Categorias", "Bebida", "Alimento" }));
        cmbCategoria.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbCategoria.setPreferredSize(new java.awt.Dimension(150, 40));

        cmbOrdenar.setBackground(new java.awt.Color(255, 249, 245));
        cmbOrdenar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbOrdenar.setForeground(new java.awt.Color(80, 59, 61));
        cmbOrdenar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ordenar por", "Código", "Nome do Produto" }));
        cmbOrdenar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbOrdenar.setPreferredSize(new java.awt.Dimension(150, 40));

        btnNovoProduto.setBackground(new java.awt.Color(183, 123, 123));
        btnNovoProduto.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnNovoProduto.setForeground(new java.awt.Color(248, 241, 234));
        btnNovoProduto.setText("+ Novo Produto");
        btnNovoProduto.setBorderPainted(false);
        btnNovoProduto.setIconTextGap(12);
        btnNovoProduto.setPreferredSize(new java.awt.Dimension(160, 40));
        btnNovoProduto.addActionListener(this::btnNovoProdutoActionPerformed);

        tblCafe.setBackground(new java.awt.Color(248, 241, 234));
        tblCafe.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        tblCafe.setForeground(new java.awt.Color(80, 59, 61));
        tblCafe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Código", "Produto", "Preço", "Categoria", "Subcategoria"
            }
        ));
        tblCafe.setGridColor(new java.awt.Color(179, 138, 104));
        tblCafe.setPreferredSize(new java.awt.Dimension(300, 80));
        tblCafeScroll.setViewportView(tblCafe);

        btnBuscar.setBackground(new java.awt.Color(183, 123, 123));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(248, 241, 234));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorderPainted(false);
        btnBuscar.setIconTextGap(12);
        btnBuscar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnVariacoes.setBackground(new java.awt.Color(132, 123, 123));
        btnVariacoes.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnVariacoes.setForeground(new java.awt.Color(248, 241, 234));
        btnVariacoes.setText("Gerenciar variações");
        btnVariacoes.setBorderPainted(false);
        btnVariacoes.setIconTextGap(12);
        btnVariacoes.setPreferredSize(new java.awt.Dimension(160, 40));

        btnEditar.setBackground(new java.awt.Color(183, 123, 123));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(248, 241, 234));
        btnEditar.setText("Editar produto");
        btnEditar.setBorderPainted(false);
        btnEditar.setIconTextGap(12);
        btnEditar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        javax.swing.GroupLayout pnlCafeteriaLayout = new javax.swing.GroupLayout(pnlCafeteria);
        pnlCafeteria.setLayout(pnlCafeteriaLayout);
        pnlCafeteriaLayout.setHorizontalGroup(
            pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCafeteriaLayout.createSequentialGroup()
                        .addGroup(pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnVariacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(tblCafeScroll, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnNovoProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                                .addComponent(campoBuscaProdutoCafeteria, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cmbOrdenar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(34, 34, 34))))
        );
        pnlCafeteriaLayout.setVerticalGroup(
            pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnNovoProduto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlCafeteriaLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addGap(40, 40, 40)
                        .addGroup(pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(campoBuscaProdutoCafeteria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbOrdenar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(37, 37, 37)
                .addComponent(tblCafeScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addGroup(pnlCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVariacoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlCafeteria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlCafeteria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>                        

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        // TODO add your handling code here:
        buscarProdutosCafeteria();
    }                                         

    private void btnNovoProdutoActionPerformed(java.awt.event.ActionEvent evt) {                                               
        // TODO add your handling code here:
        PainelCadastroProdutoCafe cadastro = new PainelCadastroProdutoCafe(gerenciador, this);

        this.removeAll();
        this.setLayout(new BorderLayout());
        this.add(cadastro, BorderLayout.CENTER);

        this.revalidate();
        this.repaint();
    }                                              

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        // TODO add your handling code here:
        ProdutoCafeteria produtoCafeteria = obterProdutoSelecionado();
        
        if (produtoCafeteria == null) {
            return;
        }
        
        PainelCadastroProdutoCafe cadastro = new PainelCadastroProdutoCafe(gerenciador, this, produtoCafeteria);
        
        this.removeAll();
        this.setLayout(new BorderLayout());
        this.add(cadastro, BorderLayout.CENTER);
        
        this.revalidate();
        this.repaint();
    }                                         


    // Variables declaration - do not modify                     
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnNovoProduto;
    private javax.swing.JButton btnVariacoes;
    private javax.swing.JTextField campoBuscaProdutoCafeteria;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JComboBox<String> cmbOrdenar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel pnlCafeteria;
    private javax.swing.JTable tblCafe;
    private javax.swing.JScrollPane tblCafeScroll;
    // End of variables declaration                   
}
