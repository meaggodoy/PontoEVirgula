package pontoevirgula.tela;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import pontoevirgula.modelo.GerenciadorProdutos;
import pontoevirgula.modelo.Produto;
import pontoevirgula.modelo.ProdutoCafeteria;
import pontoevirgula.modelo.ProdutoLivro;

public class PainelCafeteria extends javax.swing.JPanel {
    
    private final GerenciadorProdutos gerenciador;

    public PainelCafeteria(GerenciadorProdutos gerenciador) {
        initComponents();
        
        this.gerenciador = gerenciador;
        
        atualizarTabela(gerenciador.listarTodos());
    }
    
    private void atualizarTabela(ArrayList<Produto> produtos) {
        DefaultTableModel modelo = (DefaultTableModel) tblCafe.getModel();
        modelo.setRowCount(0);
        
        for (Produto produto : produtos) {
            if (produto instanceof ProdutoCafeteria cafe) {
                modelo.addRow(new Object[]{
                    cafe.getCodigo(),
                    cafe.getNome(),
                    cafe.getPreco(),
                    cafe.getCategoria(),
                    cafe.getSubCategoria(),
                });
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlLivros = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        campoBuscaLivro = new javax.swing.JTextField();
        cmbStatus = new javax.swing.JComboBox<>();
        cmbOrdenar = new javax.swing.JComboBox<>();
        btnNovoLivro = new javax.swing.JButton();
        tblCafeScroll = new javax.swing.JScrollPane();
        tblCafe = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        btnAtivar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();

        pnlLivros.setBackground(new java.awt.Color(248, 241, 234));
        pnlLivros.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 26)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(74, 36, 52));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pontoevirgula/img/icon/coffee-inicio.png"))); // NOI18N
        jLabel1.setText("Produtos da Cafeteria");
        jLabel1.setIconTextGap(12);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(80, 59, 61));
        jLabel2.setText("Confira, edite ou exclua os itens do cardápio.");

        campoBuscaLivro.setBackground(new java.awt.Color(255, 249, 245));
        campoBuscaLivro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        campoBuscaLivro.setForeground(new java.awt.Color(80, 59, 61));
        campoBuscaLivro.setToolTipText("Buscar por título, autor ou código..");
        campoBuscaLivro.setMinimumSize(new java.awt.Dimension(120, 40));
        campoBuscaLivro.setPreferredSize(new java.awt.Dimension(410, 40));

        cmbStatus.setBackground(new java.awt.Color(255, 249, 245));
        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbStatus.setForeground(new java.awt.Color(80, 59, 61));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos os Status", "Ativo", "Inativo" }));
        cmbStatus.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbStatus.setPreferredSize(new java.awt.Dimension(150, 40));

        cmbOrdenar.setBackground(new java.awt.Color(255, 249, 245));
        cmbOrdenar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbOrdenar.setForeground(new java.awt.Color(80, 59, 61));
        cmbOrdenar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ordenar por", "Categoria", "Subcategoria", " " }));
        cmbOrdenar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbOrdenar.setPreferredSize(new java.awt.Dimension(150, 40));

        btnNovoLivro.setBackground(new java.awt.Color(183, 123, 123));
        btnNovoLivro.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnNovoLivro.setForeground(new java.awt.Color(248, 241, 234));
        btnNovoLivro.setText("+ Novo Produto");
        btnNovoLivro.setBorderPainted(false);
        btnNovoLivro.setIconTextGap(12);
        btnNovoLivro.setPreferredSize(new java.awt.Dimension(160, 40));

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

        btnAtivar.setBackground(new java.awt.Color(132, 123, 123));
        btnAtivar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnAtivar.setForeground(new java.awt.Color(248, 241, 234));
        btnAtivar.setText("Ativar/Inativar produto");
        btnAtivar.setBorderPainted(false);
        btnAtivar.setIconTextGap(12);
        btnAtivar.setPreferredSize(new java.awt.Dimension(160, 40));

        btnEditar.setBackground(new java.awt.Color(183, 123, 123));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(248, 241, 234));
        btnEditar.setText("Editar produto");
        btnEditar.setBorderPainted(false);
        btnEditar.setIconTextGap(12);
        btnEditar.setPreferredSize(new java.awt.Dimension(160, 40));

        javax.swing.GroupLayout pnlLivrosLayout = new javax.swing.GroupLayout(pnlLivros);
        pnlLivros.setLayout(pnlLivrosLayout);
        pnlLivrosLayout.setHorizontalGroup(
            pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLivrosLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlLivrosLayout.createSequentialGroup()
                        .addGroup(pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlLivrosLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnAtivar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(tblCafeScroll, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlLivrosLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnNovoLivro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlLivrosLayout.createSequentialGroup()
                                .addComponent(campoBuscaLivro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmbOrdenar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(34, 34, 34))))
        );
        pnlLivrosLayout.setVerticalGroup(
            pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLivrosLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnNovoLivro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addGap(40, 40, 40)
                        .addGroup(pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(campoBuscaLivro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbOrdenar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(37, 37, 37)
                .addComponent(tblCafeScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addGroup(pnlLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAtivar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlLivros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlLivros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtivar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnNovoLivro;
    private javax.swing.JTextField campoBuscaLivro;
    private javax.swing.JComboBox<String> cmbOrdenar;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel pnlLivros;
    private javax.swing.JTable tblCafe;
    private javax.swing.JScrollPane tblCafeScroll;
    // End of variables declaration//GEN-END:variables
}
