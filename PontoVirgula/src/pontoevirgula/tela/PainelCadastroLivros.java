package pontoevirgula.tela;

import pontoevirgula.modelo.GerenciadorProdutos;
import pontoevirgula.modelo.ProdutoLivro;

import javax.swing.JOptionPane;

public class PainelCadastroLivros extends javax.swing.JPanel {

    private final GerenciadorProdutos gerenciador;
    private final PainelLivros painelLivros;
    private final ProdutoLivro livroEdicao;
    
    public PainelCadastroLivros(GerenciadorProdutos gerenciador, PainelLivros painelLivros) {
        this(gerenciador, painelLivros, null);
    }   
    
    public PainelCadastroLivros(GerenciadorProdutos gerenciador, PainelLivros painelLivros, ProdutoLivro livroEdicao) {
        initComponents();
        
        this.gerenciador = gerenciador;
        this.painelLivros = painelLivros;
        this.livroEdicao = livroEdicao;
        
        if (livroEdicao == null) {
            limparCampos();
        } else {
            preencherCampos();
        }
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCadastroLivros = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtAutor = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtEditora = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtEdicao = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtIdioma = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtISBN = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtGenero = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtPreco = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtQuantidadeEstoque = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtSinopse = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        checkStatus = new javax.swing.JCheckBox();
        btnLimpar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(1000, 700));

        pnlCadastroLivros.setBackground(new java.awt.Color(248, 241, 234));
        pnlCadastroLivros.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 26)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(74, 36, 52));
        jLabel1.setText("Cadastrar Livro");
        jLabel1.setIconTextGap(12);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(80, 59, 61));
        jLabel2.setText("Adicione um novo título ao acervo da livraria.");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(80, 59, 61));
        jLabel3.setText("Código");

        txtCodigo.setBackground(new java.awt.Color(255, 249, 245));
        txtCodigo.setForeground(new java.awt.Color(80, 59, 61));
        txtCodigo.setToolTipText("Ex.: LIV000");
        txtCodigo.setPreferredSize(new java.awt.Dimension(120, 40));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(80, 59, 61));
        jLabel4.setText("Titulo do Livro");

        txtTitulo.setBackground(new java.awt.Color(255, 249, 245));
        txtTitulo.setForeground(new java.awt.Color(80, 59, 61));
        txtTitulo.setToolTipText("Ex.: Dom Casmurro");
        txtTitulo.setPreferredSize(new java.awt.Dimension(400, 40));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(80, 59, 61));
        jLabel5.setText("Autor");

        txtAutor.setBackground(new java.awt.Color(255, 249, 245));
        txtAutor.setForeground(new java.awt.Color(80, 59, 61));
        txtAutor.setToolTipText("Ex.: Machado de Assis");
        txtAutor.setPreferredSize(new java.awt.Dimension(350, 40));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(80, 59, 61));
        jLabel6.setText("Editora");

        txtEditora.setBackground(new java.awt.Color(255, 249, 245));
        txtEditora.setForeground(new java.awt.Color(80, 59, 61));
        txtEditora.setToolTipText("Ex.: Arqueiro");
        txtEditora.setPreferredSize(new java.awt.Dimension(300, 40));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(80, 59, 61));
        jLabel7.setText("Edição");

        txtEdicao.setBackground(new java.awt.Color(255, 249, 245));
        txtEdicao.setForeground(new java.awt.Color(80, 59, 61));
        txtEdicao.setToolTipText("Ex.: 4ª");
        txtEdicao.setPreferredSize(new java.awt.Dimension(100, 40));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(80, 59, 61));
        jLabel8.setText("Idioma");

        txtIdioma.setBackground(new java.awt.Color(255, 249, 245));
        txtIdioma.setForeground(new java.awt.Color(80, 59, 61));
        txtIdioma.setToolTipText("Ex.: Inglês");
        txtIdioma.setPreferredSize(new java.awt.Dimension(150, 40));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(80, 59, 61));
        jLabel9.setText("ISBN");

        txtISBN.setBackground(new java.awt.Color(255, 249, 245));
        txtISBN.setForeground(new java.awt.Color(80, 59, 61));
        txtISBN.setToolTipText("Ex.: 12345678901");
        txtISBN.setPreferredSize(new java.awt.Dimension(150, 40));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(80, 59, 61));
        jLabel10.setText("Gênero");

        txtGenero.setBackground(new java.awt.Color(255, 249, 245));
        txtGenero.setForeground(new java.awt.Color(80, 59, 61));
        txtGenero.setToolTipText("Ex.: Romance");
        txtGenero.setPreferredSize(new java.awt.Dimension(300, 40));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(80, 59, 61));
        jLabel11.setText("Preço");

        txtPreco.setBackground(new java.awt.Color(255, 249, 245));
        txtPreco.setForeground(new java.awt.Color(80, 59, 61));
        txtPreco.setToolTipText("Ex.: 39,90");
        txtPreco.setPreferredSize(new java.awt.Dimension(100, 40));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(80, 59, 61));
        jLabel12.setText("Quantidade em Estoque");

        txtQuantidadeEstoque.setBackground(new java.awt.Color(255, 249, 245));
        txtQuantidadeEstoque.setForeground(new java.awt.Color(80, 59, 61));
        txtQuantidadeEstoque.setToolTipText("Ex.: 10");
        txtQuantidadeEstoque.setPreferredSize(new java.awt.Dimension(100, 40));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(80, 59, 61));
        jLabel13.setText("Sinopse");

        txtSinopse.setBackground(new java.awt.Color(255, 249, 245));
        txtSinopse.setForeground(new java.awt.Color(80, 59, 61));
        txtSinopse.setToolTipText("Digite aqui a sinopse");
        txtSinopse.setPreferredSize(new java.awt.Dimension(300, 40));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(80, 59, 61));
        jLabel14.setText("Status");

        checkStatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        checkStatus.setForeground(new java.awt.Color(80, 59, 61));
        checkStatus.setText("Ativo");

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

        javax.swing.GroupLayout pnlCadastroLivrosLayout = new javax.swing.GroupLayout(pnlCadastroLivros);
        pnlCadastroLivros.setLayout(pnlCadastroLivrosLayout);
        pnlCadastroLivrosLayout.setHorizontalGroup(
            pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(checkStatus)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtEditora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel6))
                                    .addGap(18, 18, 18)
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtEdicao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7))
                                    .addGap(18, 18, 18)
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtIdioma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel8))
                                    .addGap(18, 18, 18)
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel9)
                                        .addComponent(txtISBN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel10)
                                        .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                            .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel11)
                                                .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGap(18, 18, 18)
                                            .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtQuantidadeEstoque, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                    .addGap(18, 18, 18)
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel13)
                                        .addComponent(txtSinopse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                    .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel2)
                                        .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                            .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel3))
                                            .addGap(18, 18, 18)
                                            .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel4))
                                            .addGap(18, 18, 18)
                                            .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel5))))
                                    .addGap(0, 0, Short.MAX_VALUE))))
                        .addGap(46, 46, 46))))
        );
        pnlCadastroLivrosLayout.setVerticalGroup(
            pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addGap(50, 50, 50)
                        .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(18, 18, 18)
                .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtEditora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtEdicao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtIdioma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtISBN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtQuantidadeEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlCadastroLivrosLayout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSinopse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(checkStatus)
                .addGap(18, 34, Short.MAX_VALUE)
                .addGroup(pnlCadastroLivrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(60, 60, 60))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlCadastroLivros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlCadastroLivros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void limparCampos() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtEditora.setText("");
        txtEdicao.setText("");
        txtIdioma.setText("");
        txtISBN.setText("");
        txtGenero.setText("");
        txtPreco.setText("");
        txtQuantidadeEstoque.setText("");
        txtSinopse.setText("");
        checkStatus.setSelected(true);
    }
    
    private void preencherCampos() {
        txtCodigo.setText(livroEdicao.getCodigo());
        txtTitulo.setText(livroEdicao.getNome());
        txtAutor.setText(livroEdicao.getAutor());
        txtEditora.setText(livroEdicao.getEditora());
        txtEdicao.setText(String.valueOf(livroEdicao.getEdicao()));
        txtIdioma.setText(livroEdicao.getIdioma());
        txtISBN.setText(livroEdicao.getISBN());
        txtGenero.setText(livroEdicao.getGenero());
        txtSinopse.setText(livroEdicao.getSinopse());
        
        txtPreco.setText(String.valueOf(livroEdicao.getPreco()));
        
        txtQuantidadeEstoque.setText(String.valueOf(livroEdicao.getQuantidadeEstoque()));
        
        checkStatus.setSelected(livroEdicao.getStatus());

        txtCodigo.setEditable(false);
        jLabel1.setText("Editar Livro");
        jLabel2.setText("Atualize as informações do livro.");
        btnSalvar.setText("Salvar alterações");
        btnLimpar.setText("Restaurar");
    }
        
    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        // TODO add your handling code here:
        if (livroEdicao == null) {
            limparCampos();
        } else {
            preencherCampos();
        }
    }//GEN-LAST:event_btnLimparActionPerformed

    private boolean validarCadastro(double preco, int quantidadeEstoque, int edicao) {

        if (txtCodigo.getText().trim().isEmpty() || txtTitulo.getText().trim().isEmpty() || txtAutor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha os campos obrigatórios!");
            return false;
        }

        if (!Double.isFinite(preco) || preco <= 0) {
            JOptionPane.showMessageDialog(this, "O preço deve ser um valor positivo e válido!");
            return false;
        }

        if (quantidadeEstoque < 0) {
            JOptionPane.showMessageDialog(this, "O estoque não pode ser negativo!");
            return false;
        }

        if (edicao <= 0) {
            JOptionPane.showMessageDialog(this, "Informe uma edição válida!");
            return false;
        }

        return true;
    }
    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        String codigo = txtCodigo.getText().trim();
        String titulo = txtTitulo.getText().trim();
        String autor = txtAutor.getText().trim();
        String editora = txtEditora.getText().trim();
        String idioma = txtIdioma.getText().trim();
        String isbn = txtISBN.getText().trim();
        String genero = txtGenero.getText().trim();
        String sinopse = txtSinopse.getText().trim();
        boolean status = checkStatus.isSelected();

        double preco;
        int quantidadeEstoque;
        int edicao;

        // Conversão dos valores numéricos
        try {
            preco = Double.parseDouble(txtPreco.getText().trim().replace(",", "."));
            quantidadeEstoque = Integer.parseInt(txtQuantidadeEstoque.getText().trim());
            edicao = Integer.parseInt(txtEdicao.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe um preço, estoque e edição válidos!");
            return;
        }

        // Validação dos dados
        if (!validarCadastro(preco, quantidadeEstoque, edicao)) {
            return;
        }

        if (livroEdicao == null) {
            // Instanciação do livro
            ProdutoLivro livro = new ProdutoLivro(
                    codigo,
                    titulo,
                    preco,
                    quantidadeEstoque,
                    isbn,
                    sinopse,
                    genero,
                    autor,
                    editora,
                    edicao,
                    idioma,
                    status
            );

            // Cadastro do livro
            if (!gerenciador.adicionarProduto(livro)) {
                JOptionPane.showMessageDialog(this, "Já existe um produto cadastrado com esse código!");

                txtCodigo.requestFocusInWindow();
                return;
            }
            
            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
        } else {
            // Modo edição
            livroEdicao.setNome(titulo);
            livroEdicao.setPreco(preco);
            livroEdicao.setQuantidadeEstoque(quantidadeEstoque);
            livroEdicao.setISBN(isbn);
            livroEdicao.setSinopse(sinopse);
            livroEdicao.setGenero(genero);
            livroEdicao.setAutor(autor);
            livroEdicao.setEditora(editora);
            livroEdicao.setEdicao(edicao);
            livroEdicao.setIdioma(idioma);
            livroEdicao.setStatus(status);

            JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
        }
        
        painelLivros.voltarListagem();
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        // TODO add your handling code here:
        painelLivros.voltarListagem();
    }//GEN-LAST:event_btnVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JCheckBox checkStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel pnlCadastroLivros;
    private javax.swing.JTextField txtAutor;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtEdicao;
    private javax.swing.JTextField txtEditora;
    private javax.swing.JTextField txtGenero;
    private javax.swing.JTextField txtISBN;
    private javax.swing.JTextField txtIdioma;
    private javax.swing.JTextField txtPreco;
    private javax.swing.JTextField txtQuantidadeEstoque;
    private javax.swing.JTextField txtSinopse;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}