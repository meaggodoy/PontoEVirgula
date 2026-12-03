package pontoevirgula.tela;

//importação das bibliotecas criadas
import pontoevirgula.modelo.GerenciadorProdutos;
import pontoevirgula.modelo.Produto;
import pontoevirgula.modelo.ProdutoLivro;

//importação de bibliotecas de funcionalidades java
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.util.Comparator;
import javax.swing.JOptionPane;

public class PainelLivros extends javax.swing.JPanel {
    
    private final GerenciadorProdutos gerenciador;

    public PainelLivros(GerenciadorProdutos gerenciador) {
        initComponents();
        
        this.gerenciador = gerenciador;
        
        EstiloCafe.personalizarTabela(tblLivros);
        EstiloCafe.personalizarScroll(tblLivrosScroll);
        
        cmbStatus.addActionListener(e -> buscarLivros());
        cmbOrdenar.addActionListener(e -> buscarLivros());
        
        buscarLivros();
    }
    
    public void voltarListagem() {
        this.removeAll();
        this.setLayout(new BorderLayout());
        this.add(pnlLivros, BorderLayout.CENTER);

        atualizarTabela(gerenciador.listarTodos());

        this.revalidate();
        this.repaint();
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
        tblLivrosScroll = new javax.swing.JScrollPane();
        tblLivros = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        btnAtivar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(1000, 700));

        pnlLivros.setBackground(new java.awt.Color(248, 241, 234));
        pnlLivros.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 26)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(74, 36, 52));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pontoevirgula/img/icon/open-book-inicio.png"))); // NOI18N
        jLabel1.setText("Livros");
        jLabel1.setIconTextGap(12);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(80, 59, 61));
        jLabel2.setText("Gerencie o acervo da livraria.");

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
        cmbOrdenar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ordenar por", "Código", "Título", "Autor", " " }));
        cmbOrdenar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbOrdenar.setPreferredSize(new java.awt.Dimension(150, 40));

        btnNovoLivro.setBackground(new java.awt.Color(183, 123, 123));
        btnNovoLivro.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnNovoLivro.setForeground(new java.awt.Color(248, 241, 234));
        btnNovoLivro.setText("+ Novo Livro");
        btnNovoLivro.setBorderPainted(false);
        btnNovoLivro.setIconTextGap(12);
        btnNovoLivro.setPreferredSize(new java.awt.Dimension(160, 40));
        btnNovoLivro.addActionListener(this::btnNovoLivroActionPerformed);

        tblLivros.setBackground(new java.awt.Color(248, 241, 234));
        tblLivros.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        tblLivros.setForeground(new java.awt.Color(80, 59, 61));
        tblLivros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Código", "Título", "Autor", "Preço", "Estoque", "Status"
            }
        ));
        tblLivros.setGridColor(new java.awt.Color(179, 138, 104));
        tblLivros.setPreferredSize(new java.awt.Dimension(300, 80));
        tblLivrosScroll.setViewportView(tblLivros);

        btnBuscar.setBackground(new java.awt.Color(183, 123, 123));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(248, 241, 234));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorderPainted(false);
        btnBuscar.setIconTextGap(12);
        btnBuscar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnAtivar.setBackground(new java.awt.Color(132, 123, 123));
        btnAtivar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnAtivar.setForeground(new java.awt.Color(248, 241, 234));
        btnAtivar.setText("Ativar/Inativar livro");
        btnAtivar.setBorderPainted(false);
        btnAtivar.setIconTextGap(12);
        btnAtivar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnAtivar.addActionListener(this::btnAtivarActionPerformed);

        btnEditar.setBackground(new java.awt.Color(183, 123, 123));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(248, 241, 234));
        btnEditar.setText("Editar livro");
        btnEditar.setBorderPainted(false);
        btnEditar.setIconTextGap(12);
        btnEditar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnEditar.addActionListener(this::btnEditarActionPerformed);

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
                            .addComponent(tblLivrosScroll, javax.swing.GroupLayout.Alignment.LEADING)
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
                .addComponent(tblLivrosScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void atualizarTabela(ArrayList<Produto> produtos) {
        DefaultTableModel modelo = (DefaultTableModel) tblLivros.getModel();
        modelo.setRowCount(0);
        
        for (Produto produto : produtos) {
            if (produto instanceof ProdutoLivro livro) {
                String status;

                if (livro.getStatus()) {
                    status = "Ativo";
                } else {
                    status = "Inativo";
                }
                modelo.addRow(new Object[]{
                    livro.getCodigo(),
                    livro.getNome(),
                    livro.getAutor(),
                    EstiloCafe.moeda(livro.getPreco()),
                    livro.getQuantidadeEstoque(),
                    status,
                });
            }
        }
    }
    
    private void ordenarLivros(ArrayList<Produto> livros, String ordenar) {
        switch (ordenar) {
            case "Código":
                livros.sort(Comparator.comparing(Produto::getCodigo, String.CASE_INSENSITIVE_ORDER));
                break;
            case "Título":
                livros.sort(Comparator.comparing(Produto::getNome, String.CASE_INSENSITIVE_ORDER));
                break;
            case "Autor":
                livros.sort(Comparator.comparing(produto -> ((ProdutoLivro) produto).getAutor(), String.CASE_INSENSITIVE_ORDER));
                break;
            default:
                break;
        }
    }
    
    private ArrayList<Produto> filtrarLivros(String busca, String status) {
        ArrayList<Produto> encontrados = new ArrayList<>();
        busca = busca.toLowerCase();

        for (Produto produto : gerenciador.listarTodos()) {
            if (produto instanceof ProdutoLivro livro) {

                boolean correspondeBusca =  livro.getCodigo().toLowerCase().contains(busca) || livro.getNome().toLowerCase().contains(busca) || livro.getAutor().toLowerCase().contains(busca);
                boolean correspondeStatus = status.equals("Todos os Status") || (status.equals("Ativo") && livro.getStatus()) || (status.equals("Inativo") && !livro.getStatus());

                if (correspondeBusca && correspondeStatus) {
                    encontrados.add(livro);
                }
            }
        }

        return encontrados;
    }
    
    private void buscarLivros() {
        String busca = campoBuscaLivro.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();
        String ordenar = (String) cmbOrdenar.getSelectedItem();

        ArrayList<Produto> encontrados = filtrarLivros(busca, status);

        ordenarLivros(encontrados, ordenar);

        atualizarTabela(encontrados);
    }
    
    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscarLivros();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnNovoLivroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoLivroActionPerformed
        // TODO add your handling code here:
        PainelCadastroLivros cadastro = new PainelCadastroLivros(gerenciador, this);

        this.removeAll();
        this.setLayout(new BorderLayout());
        this.add(cadastro, BorderLayout.CENTER);

        this.revalidate();
        this.repaint();
    }//GEN-LAST:event_btnNovoLivroActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        ProdutoLivro livro = obterLivroSelecionado();
        
        if (livro == null) {
            return;
        }
        
        PainelCadastroLivros cadastro = new PainelCadastroLivros(gerenciador, this, livro);
        
        this.removeAll();
        this.setLayout(new BorderLayout());
        this.add(cadastro, BorderLayout.CENTER);
        
        this.revalidate();
        this.repaint();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnAtivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtivarActionPerformed
        // TODO add your handling code here:
        ProdutoLivro livro = obterLivroSelecionado();
        
        if (livro == null) {
            return;
        }
        
        String acao = livro.getStatus() ? "inativar" : "ativar";

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja " + acao + " o livro " + livro.getNome() + "?",
                "Alteração de status",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            livro.setStatus(!livro.getStatus());
            buscarLivros();
        }
    }//GEN-LAST:event_btnAtivarActionPerformed

    private ProdutoLivro obterLivroSelecionado() {
        int linha = tblLivros.getSelectedRow();
        
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um livro");
            return null;
        }
        
        String codigo = (String) tblLivros.getValueAt(linha, 0);
        
        for (Produto produto : gerenciador.buscarPorCodigo(codigo)) {
            if (produto instanceof ProdutoLivro livro && livro.getCodigo().equals(codigo)) {
                return livro;
            }
        }
        
        return null;
    }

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
    private javax.swing.JTable tblLivros;
    private javax.swing.JScrollPane tblLivrosScroll;
    // End of variables declaration//GEN-END:variables
}