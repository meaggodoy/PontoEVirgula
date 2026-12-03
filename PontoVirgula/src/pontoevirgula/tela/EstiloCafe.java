package pontoevirgula.tela;

import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

final class EstiloCafe {
    static final Color FUNDO = new Color(248, 241, 234);
    static final Color CAMPO = new Color(255, 249, 245);
    static final Color VINHO = new Color(74, 36, 52);
    static final Color TEXTO = new Color(80, 59, 61);
    static final Color ROSA = new Color(183, 123, 123);
    static final Color BORDA = new Color(217, 195, 179);
    static final Locale BR = Locale.forLanguageTag("pt-BR");
    private EstiloCafe() {}

    static JPanel painel(LayoutManager layout) {
        JPanel p = new JPanel(layout); p.setBackground(FUNDO); return p;
    }
    static JPanel pagina() {
        JPanel p = painel(new BorderLayout(18, 22));
        p.setBorder(BorderFactory.createEmptyBorder(32, 38, 32, 38));
        p.setPreferredSize(new Dimension(1000, 700)); return p;
    }
    static JLabel label(String texto) {
        JLabel l = new JLabel(texto); l.setFont(new Font("Segoe UI", Font.PLAIN, 14)); l.setForeground(TEXTO); return l;
    }
    static JLabel titulo(String texto) {
        JLabel l = label(texto); l.setFont(new Font("Georgia", Font.BOLD, 26)); l.setForeground(VINHO); return l;
    }
    static JPanel cabecalho(String titulo, String subtitulo) {
        JPanel p = painel(new GridLayout(0, 1, 0, 7)); p.add(titulo(titulo)); p.add(label(subtitulo)); return p;
    }
    static JButton botao(String texto, boolean principal) {
        JButton b = new JButton(texto); b.setBackground(principal ? ROSA : new Color(132, 123, 123));
        b.setForeground(Color.WHITE); b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        b.setFocusPainted(false); b.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        b.setOpaque(true); b.setContentAreaFilled(true); return b;
    }
    static JTextField campo() {
        JTextField t = new JTextField(14); t.setBackground(CAMPO); t.setForeground(TEXTO);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDA), BorderFactory.createEmptyBorder(8, 8, 8, 8))); return t;
    }
    static <T> JComboBox<T> combo(T[] itens) {
        JComboBox<T> c = new JComboBox<>(itens); c.setBackground(CAMPO); c.setForeground(TEXTO);
        c.setFont(new Font("Segoe UI", Font.PLAIN, 14)); c.setPreferredSize(new Dimension(145, 36)); return c;
    }
    static void linha(JPanel form, int row, String texto, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints(); c.gridx=0; c.gridy=row; c.anchor=GridBagConstraints.WEST;
        c.insets=new Insets(7,0,7,12); form.add(label(texto),c);
        c.gridx=1; c.weightx=1; c.fill=GridBagConstraints.HORIZONTAL; c.insets=new Insets(7,0,7,0); form.add(campo,c);
    }
    static DefaultTableModel modelo(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
    }
    static JTable tabela(DefaultTableModel modelo) {
        JTable t = new JTable(modelo); t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setRowHeight(34); t.setBackground(CAMPO); t.setForeground(TEXTO); t.setFillsViewportHeight(true);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); t.setSelectionBackground(new Color(228,201,197));
        t.setSelectionForeground(VINHO); t.setShowVerticalLines(false); t.setGridColor(BORDA);
        t.getTableHeader().setBackground(new Color(235,220,208)); t.getTableHeader().setForeground(VINHO);
        t.getTableHeader().setReorderingAllowed(false); return t;
    }
    static void personalizarTabela(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setRowHeight(34);

        t.setBackground(CAMPO);
        t.setForeground(TEXTO);

        t.setPreferredSize(null);
        t.setFillsViewportHeight(true);

        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setSelectionBackground(new Color(228, 201, 197));
        t.setSelectionForeground(VINHO);

        t.setShowVerticalLines(false);
        t.setGridColor(BORDA);

        t.getTableHeader().setBackground(
                new Color(235, 220, 208));

        t.getTableHeader().setForeground(VINHO);

        t.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        t.getTableHeader().setReorderingAllowed(false);

        t.getTableHeader().setPreferredSize(
                new Dimension(0, 40));
    }
    static void personalizarScroll(JScrollPane scroll) {
        scroll.setBorder(
                BorderFactory.createLineBorder(BORDA));

        scroll.getViewport().setBackground(CAMPO);
    }
    static JScrollPane scroll(JTable tabela) {
        JScrollPane s = new JScrollPane(tabela); s.setBorder(BorderFactory.createLineBorder(BORDA)); s.getViewport().setBackground(CAMPO); return s;
    }
    static JPanel acoes(JButton... botoes) {
        JPanel p = painel(new FlowLayout(FlowLayout.RIGHT,8,0)); for(JButton b:botoes) p.add(b); return p;
    }
    static void erro(Component c, String mensagem) { JOptionPane.showMessageDialog(c,mensagem,"Atenção",JOptionPane.WARNING_MESSAGE); }
    static boolean confirmar(Component c,String mensagem) { return JOptionPane.showConfirmDialog(c,mensagem,"Confirmação",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION; }
    static double numero(String texto) {
        double n = Double.parseDouble(texto.trim().replace(',', '.'));
        if(!Double.isFinite(n)) throw new NumberFormatException(); return n;
    }
    static String moeda(double n) { return NumberFormat.getCurrencyInstance(BR).format(n); }
    static String quantidade(double n) { NumberFormat f=NumberFormat.getNumberInstance(BR); f.setGroupingUsed(false); f.setMaximumFractionDigits(8); return f.format(n); }
    static String custoUnitario(double n) { NumberFormat f=NumberFormat.getCurrencyInstance(BR); f.setMaximumFractionDigits(8); return f.format(n); }
    static int linhaSelecionada(JTable t) { int r=t.getSelectedRow(); return r<0 ? -1 : t.convertRowIndexToModel(r); }
    static void observar(JTextField campo, Runnable atualizar) {
        campo.getDocument().addDocumentListener(new DocumentListener(){
            public void insertUpdate(DocumentEvent e){atualizar.run();}
            public void removeUpdate(DocumentEvent e){atualizar.run();}
            public void changedUpdate(DocumentEvent e){atualizar.run();}
        });
    }
}
