package pontoevirgula.tela;

import javax.swing.JOptionPane;
import pontoevirgula.modelo.GerenciadorProdutos;
import pontoevirgula.modelo.ProdutoCafeteria;

import java.awt.Frame;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import pontoevirgula.modelo.VariacaoProduto;

public class PainelCadastroProdutoCafe extends javax.swing.JPanel {

    private final GerenciadorProdutos gerenciador;
    private final PainelCafeteria painelCafeteria;
    private final ProdutoCafeteria cafeEdicao;
    private final ArrayList<VariacaoProduto> variacoes = new ArrayList<>();
    
    public PainelCadastroProdutoCafe(GerenciadorProdutos gerenciador, PainelCafeteria painelCafeteria) {
        this(gerenciador, painelCafeteria, null);
    }
    
    public PainelCadastroProdutoCafe(GerenciadorProdutos gerenciador, PainelCafeteria painelCafeteria, ProdutoCafeteria cafeEdicao) {
        initComponents();
        
        this.gerenciador = gerenciador;
        this.painelCafeteria = painelCafeteria;
        this.cafeEdicao = cafeEdicao;
        
        if (cafeEdicao == null) {
            limparCampos();
        } else {
            preencherCampos();
        }
    }
    
    private void limparCampos() {
        txtCodigo.setText("");
        txtNomeProduto.setText("");
        txtCategoria.setText("");
        txtSubCategoria.setText("");
        txtPreco.setText("");
    }
    
    private void preencherCampos() {
        txtCodigo.setText(cafeEdicao.getCodigo());
        txtNomeProduto.setText(cafeEdicao.getNome());
        txtCategoria.setText(cafeEdicao.getCategoria());
        txtSubCategoria.setText(cafeEdicao.getSubCategoria());
        
        txtPreco.setText(String.valueOf(cafeEdicao.getPreco()));
        
        txtCodigo.setEditable(false);
        jLabel1.setText("Editar Produto da Cafeteria");
        jLabel2.setText("Atualize as informações do produto.");
        btnSalvar.setText("Salvar alterações");
        btnLimpar.setText("Restaurar");
    }
    
    private boolean validarCadastro(double preco) {

        if (txtCodigo.getText().trim().isEmpty() || txtNomeProduto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha os campos obrigatórios!");
            return false;
        }

        if (!Double.isFinite(preco) || preco <= 0) {
            JOptionPane.showMessageDialog(this, "O preço deve ser um valor positivo e válido!");
            return false;
        }

        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCadastroProdutosCafeteria = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtNomeProduto = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtCategoria = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtSubCategoria = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtPreco = new javax.swing.JTextField();
        btnLimpar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        tblVariacoesScroll = new javax.swing.JScrollPane();
        tblVariacoes = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        btnAdicionarVariacao = new javax.swing.JButton();

        pnlCadastroProdutosCafeteria.setBackground(new java.awt.Color(248, 241, 234));
        pnlCadastroProdutosCafeteria.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(74, 36, 52));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pontoevirgula/img/icon/coffee-inicio.png"))); // NOI18N
        jLabel1.setText("Variações");
        jLabel1.setIconTextGap(12);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(80, 59, 61));
        jLabel2.setText("Registre uma nova bebida ou alimento do cardápio.");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(80, 59, 61));
        jLabel3.setText("Código");

        txtCodigo.setBackground(new java.awt.Color(255, 249, 245));
        txtCodigo.setForeground(new java.awt.Color(80, 59, 61));
        txtCodigo.setToolTipText("Ex.: CAF001");
        txtCodigo.setPreferredSize(new java.awt.Dimension(120, 40));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(80, 59, 61));
        jLabel4.setText("Nome do Produto");

        txtNomeProduto.setBackground(new java.awt.Color(255, 249, 245));
        txtNomeProduto.setForeground(new java.awt.Color(80, 59, 61));
        txtNomeProduto.setToolTipText("Ex.: Cappuccino");
        txtNomeProduto.setPreferredSize(new java.awt.Dimension(400, 40));
        txtNomeProduto.setRequestFocusEnabled(false);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(80, 59, 61));
        jLabel6.setText("Categoria");

        txtCategoria.setBackground(new java.awt.Color(255, 249, 245));
        txtCategoria.setForeground(new java.awt.Color(80, 59, 61));
        txtCategoria.setToolTipText("Ex.: Bebida");
        txtCategoria.setPreferredSize(new java.awt.Dimension(250, 40));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(80, 59, 61));
        jLabel7.setText("Subcategoria");

        txtSubCategoria.setBackground(new java.awt.Color(255, 249, 245));
        txtSubCategoria.setForeground(new java.awt.Color(80, 59, 61));
        txtSubCategoria.setToolTipText("Ex.: Cafés");
        txtSubCategoria.setPreferredSize(new java.awt.Dimension(270, 40));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(80, 59, 61));
        jLabel11.setText("Preço");

        txtPreco.setBackground(new java.awt.Color(255, 249, 245));
        txtPreco.setForeground(new java.awt.Color(80, 59, 61));
        txtPreco.setToolTipText("Ex.: 39,90");
        txtPreco.setPreferredSize(new java.awt.Dimension(150, 40));

        btnLimpar.setBackground(new java.awt.Color(132, 123, 123));
        btnLimpar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnLimpar.setForeground(new java.awt.Color(248, 241, 234));
        btnLimpar.setText("Limpar");
        btnLimpar.setBorderPainted(false);
        btnLimpar.setIconTextGap(12);
        btnLimpar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnLimpar.addActionListener(this::btnLimparActionPerformed);

        btnSalvar.setBackground(new java.awt.Color(183, 123, 123));
        btnSalvar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnSalvar.setForeground(new java.awt.Color(248, 241, 234));
        btnSalvar.setText("Salvar");
        btnSalvar.setBorderPainted(false);
        btnSalvar.setIconTextGap(12);
        btnSalvar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnVoltar.setBackground(new java.awt.Color(132, 123, 123));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(248, 241, 234));
        btnVoltar.setText("Voltar");
        btnVoltar.setBorderPainted(false);
        btnVoltar.setIconTextGap(12);
        btnVoltar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        tblVariacoes.setBackground(new java.awt.Color(248, 241, 234));
        tblVariacoes.setForeground(new java.awt.Color(80, 59, 61));
        tblVariacoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Variação", "Volume", "Ajuste", "Preço"
            }
        ));
        tblVariacoes.setGridColor(new java.awt.Color(179, 138, 104));
        tblVariacoesScroll.setViewportView(tblVariacoes);

        jLabel5.setFont(new java.awt.Font("Georgia", 1, 26)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(74, 36, 52));
        jLabel5.setText("Cadastrar Produto da Cafeteria");
        jLabel5.setIconTextGap(12);

        btnAdicionarVariacao.setBackground(new java.awt.Color(183, 123, 123));
        btnAdicionarVariacao.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnAdicionarVariacao.setForeground(new java.awt.Color(248, 241, 234));
        btnAdicionarVariacao.setText("Adicionar Variação");
        btnAdicionarVariacao.setBorderPainted(false);
        btnAdicionarVariacao.setIconTextGap(12);
        btnAdicionarVariacao.setPreferredSize(new java.awt.Dimension(160, 40));
        btnAdicionarVariacao.addActionListener(this::btnAdicionarVariacaoActionPerformed);

        javax.swing.GroupLayout pnlCadastroProdutosCafeteriaLayout = new javax.swing.GroupLayout(pnlCadastroProdutosCafeteria);
        pnlCadastroProdutosCafeteria.setLayout(pnlCadastroProdutosCafeteriaLayout);
        pnlCadastroProdutosCafeteriaLayout.setHorizontalGroup(
            pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(0, 539, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 408, Short.MAX_VALUE)
                                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6)
                                            .addComponent(txtCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel11)
                                            .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(jLabel7)
                                    .addComponent(txtSubCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3))
                                .addGap(18, 18, 18)
                                .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                        .addComponent(txtNomeProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(btnAdicionarVariacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(tblVariacoesScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))))))
                        .addGap(46, 46, 46))))
            .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                    .addGap(48, 48, 48)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(524, Short.MAX_VALUE)))
        );
        pnlCadastroProdutosCafeteriaLayout.setVerticalGroup(
            pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(jLabel2)
                        .addGap(50, 50, 50)
                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSubCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel1)
                            .addComponent(btnAdicionarVariacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomeProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tblVariacoesScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 172, Short.MAX_VALUE)
                .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(60, 60, 60))
            .addGroup(pnlCadastroProdutosCafeteriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlCadastroProdutosCafeteriaLayout.createSequentialGroup()
                    .addGap(43, 43, 43)
                    .addComponent(jLabel5)
                    .addContainerGap(627, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlCadastroProdutosCafeteria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlCadastroProdutosCafeteria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:
        painelCafeteria.voltarListagem();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        // TODO add your handling code here:
        if (cafeEdicao == null) {
            limparCampos();
        } else {
            preencherCampos();
        }
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        // TODO add your handling code here:
        String codigo = txtCodigo.getText().trim();
        String nomeProduto = txtNomeProduto.getText().trim();
        String categoria = txtCategoria.getText().trim();
        String subCategoria = txtSubCategoria.getText().trim();
        
        double preco;
        
        // Conversão dos valores numéricos
        try {
            preco = Double.parseDouble(txtPreco.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe um preço válido!");
            return;
        }

        // Validação dos dados
        if (!validarCadastro(preco)) {
            return;
        }
        
        if (cafeEdicao == null) {
            // Instanciação do produto da cafeteria
            ProdutoCafeteria livro = new ProdutoCafeteria(
                    codigo,
                    nomeProduto,
                    preco,
                    categoria,
                    subCategoria
            );

            // Cadastro do produto da cafeteria
            if (!gerenciador.adicionarProduto(livro)) {
                JOptionPane.showMessageDialog(this, "Já existe um produto cadastrado com esse código!");

                txtCodigo.requestFocusInWindow();
                return;
            }
            
            JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
        } else {
            // Modo edição
            cafeEdicao.setNome(nomeProduto);
            cafeEdicao.setPreco(preco);
            cafeEdicao.setCategoria(categoria);
            cafeEdicao.setSubCategoria(subCategoria);

            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
        }
        
        painelCafeteria.voltarListagem();
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnAdicionarVariacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarVariacaoActionPerformed
        // TODO add your handling code here:
        double precoBase;

        try {
            precoBase = Double.parseDouble(
                    txtPreco.getText().trim().replace(",", "."));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Informe o preço base do produto!");
            return;
        }

        if (!Double.isFinite(precoBase) || precoBase <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Informe um preço base válido!");
            return;
        }

        Frame janelaPrincipal = (Frame) SwingUtilities.getWindowAncestor(this);
        
        DialogVariacaoProduto dialog = new DialogVariacaoProduto(janelaPrincipal, true, precoBase);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }//GEN-LAST:event_btnAdicionarVariacaoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarVariacao;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel pnlCadastroProdutosCafeteria;
    private javax.swing.JTable tblVariacoes;
    private javax.swing.JScrollPane tblVariacoesScroll;
    private javax.swing.JTextField txtCategoria;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNomeProduto;
    private javax.swing.JTextField txtPreco;
    private javax.swing.JTextField txtSubCategoria;
    // End of variables declaration//GEN-END:variables
}
