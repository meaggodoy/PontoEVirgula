package pontoevirgula.tela;

import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

public class DialogVariacaoProduto extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogVariacaoProduto.class.getName());
    
    private final double precoBase;

    public DialogVariacaoProduto(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        this.precoBase = precoBase;
        
        txtAjustePreco.setText("0,00");

        configurarEventos();
        atualizarPrecoFinal();
    }
    
    private void atualizarPrecoFinal() {
        try {
            double ajuste = Double.parseDouble(
                    txtAjustePreco.getText().trim().replace(",", "."));

            double precoFinal = precoBase + ajuste;

            if (!Double.isFinite(precoFinal) || precoFinal <= 0) {
                lblPrecoFinal.setText("Preço inválido");
                return;
            }

            lblPrecoFinal.setText(
                    String.format("Preço final: R$ %.2f", precoFinal));

        } catch (NumberFormatException e) {
            lblPrecoFinal.setText("Preço final: —");
        }
    }
    
    private void configurarEventos() {
        txtAjustePreco.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                atualizarPrecoFinal();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                atualizarPrecoFinal();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                atualizarPrecoFinal();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cmbTamanho = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtIdVariacao = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtQuantidadePorcao = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbUnidadeMedida = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtAjustePreco = new javax.swing.JTextField();
        btnSalvar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        lblPrecoFinal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(248, 241, 234));

        jPanel1.setBackground(new java.awt.Color(248, 241, 234));
        jPanel1.setPreferredSize(new java.awt.Dimension(500, 300));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(74, 36, 52));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pontoevirgula/img/icon/coffee-inicio.png"))); // NOI18N
        jLabel1.setText("Variações");
        jLabel1.setIconTextGap(12);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(80, 59, 61));
        jLabel3.setText("ID da variação");

        cmbTamanho.setBackground(new java.awt.Color(255, 249, 245));
        cmbTamanho.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbTamanho.setForeground(new java.awt.Color(80, 59, 61));
        cmbTamanho.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione um tamanho", "Pequeno", "Médio", "Grande", "Único" }));
        cmbTamanho.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbTamanho.setPreferredSize(new java.awt.Dimension(150, 40));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(80, 59, 61));
        jLabel4.setText("Tamanho");

        txtIdVariacao.setBackground(new java.awt.Color(255, 249, 245));
        txtIdVariacao.setForeground(new java.awt.Color(80, 59, 61));
        txtIdVariacao.setToolTipText("Ex.: LIV000");
        txtIdVariacao.setPreferredSize(new java.awt.Dimension(120, 40));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(80, 59, 61));
        jLabel5.setText("Quantidade");

        txtQuantidadePorcao.setBackground(new java.awt.Color(255, 249, 245));
        txtQuantidadePorcao.setForeground(new java.awt.Color(80, 59, 61));
        txtQuantidadePorcao.setToolTipText("Ex.: LIV000");
        txtQuantidadePorcao.setPreferredSize(new java.awt.Dimension(120, 40));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(80, 59, 61));
        jLabel6.setText("Medida");

        cmbUnidadeMedida.setBackground(new java.awt.Color(255, 249, 245));
        cmbUnidadeMedida.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cmbUnidadeMedida.setForeground(new java.awt.Color(80, 59, 61));
        cmbUnidadeMedida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "mL", "L", "cm", "m", "g", "kg", "un" }));
        cmbUnidadeMedida.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(179, 138, 104), 1, true));
        cmbUnidadeMedida.setPreferredSize(new java.awt.Dimension(150, 40));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(80, 59, 61));
        jLabel7.setText("Ajuste de preço");

        txtAjustePreco.setBackground(new java.awt.Color(255, 249, 245));
        txtAjustePreco.setForeground(new java.awt.Color(80, 59, 61));
        txtAjustePreco.setToolTipText("Ex.: LIV000");
        txtAjustePreco.setPreferredSize(new java.awt.Dimension(120, 40));

        btnSalvar.setBackground(new java.awt.Color(183, 123, 123));
        btnSalvar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnSalvar.setForeground(new java.awt.Color(248, 241, 234));
        btnSalvar.setText("Salvar");
        btnSalvar.setBorderPainted(false);
        btnSalvar.setIconTextGap(12);
        btnSalvar.setPreferredSize(new java.awt.Dimension(160, 40));

        btnVoltar.setBackground(new java.awt.Color(132, 123, 123));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(248, 241, 234));
        btnVoltar.setText("Voltar");
        btnVoltar.setBorderPainted(false);
        btnVoltar.setIconTextGap(12);
        btnVoltar.setPreferredSize(new java.awt.Dimension(160, 40));
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        lblPrecoFinal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPrecoFinal.setForeground(new java.awt.Color(80, 59, 61));
        lblPrecoFinal.setText("Preço final");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtAjustePreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtIdVariacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(cmbTamanho, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(txtQuantidadePorcao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(cmbUnidadeMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(lblPrecoFinal))))
                .addContainerGap(49, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtQuantidadePorcao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbUnidadeMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel6)
                            .addGap(52, 52, 52)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtIdVariacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbTamanho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(52, 52, 52)))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(lblPrecoFinal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtAjustePreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 300, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 200, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cmbTamanho;
    private javax.swing.JComboBox<String> cmbUnidadeMedida;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblPrecoFinal;
    private javax.swing.JTextField txtAjustePreco;
    private javax.swing.JTextField txtIdVariacao;
    private javax.swing.JTextField txtQuantidadePorcao;
    // End of variables declaration//GEN-END:variables
}
