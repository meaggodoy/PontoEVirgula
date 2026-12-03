package pontoevirgula.tela;

import java.awt.*;
import javax.swing.*;
import pontoevirgula.modelo.VariacaoProduto;
import static pontoevirgula.tela.EstiloCafe.*;

public class DialogVariacaoProduto extends JDialog {
    private final double precoBase;
    private final VariacaoProduto original;
    private VariacaoProduto resultado;
    private final JTextField txtIdVariacao=campo(), txtQuantidadePorcao=campo(), txtAjustePreco=campo();
    private final JComboBox<String> cmbTamanho=combo(new String[]{"Selecione um tamanho","Pequeno","Médio","Grande","Único"});
    private final JComboBox<String> cmbUnidadeMedida=combo(new String[]{"mL","L","g","kg","un","cm","m"});
    private final JLabel lblPrecoFinal=label("Preço final: —");

    public DialogVariacaoProduto(Frame parent, boolean modal, double precoBase) { this(parent,modal,precoBase,null); }
    public DialogVariacaoProduto(Frame parent, boolean modal, double precoBase, VariacaoProduto original) {
        super(parent,modal); this.precoBase=precoBase; this.original=original;
        setTitle(original==null?"Nova variação":"Editar variação"); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel p=painel(new BorderLayout(15,15)); p.setBorder(BorderFactory.createEmptyBorder(24,28,24,28));
        p.add(cabecalho(getTitle(),"Preço base: "+moeda(precoBase)),BorderLayout.NORTH);
        JPanel form=painel(new GridBagLayout());
        linha(form,0,"ID da variação",txtIdVariacao); linha(form,1,"Tamanho",cmbTamanho);
        linha(form,2,"Quantidade da porção",txtQuantidadePorcao); linha(form,3,"Unidade de medida",cmbUnidadeMedida);
        linha(form,4,"Ajuste de preço (R$)",txtAjustePreco); linha(form,5,"Valor calculado",lblPrecoFinal);
        p.add(form,BorderLayout.CENTER);
        JButton voltar=botao("Cancelar",false), salvar=botao(original==null?"Adicionar":"Salvar",true);
        voltar.addActionListener(e->dispose()); salvar.addActionListener(e->salvar());
        p.add(acoes(voltar,salvar),BorderLayout.SOUTH); setContentPane(p); getRootPane().setDefaultButton(salvar);
        txtAjustePreco.setText("0,00");
        if(original!=null){
            txtIdVariacao.setText(String.valueOf(original.getIdVariacao())); txtIdVariacao.setEditable(false);
            cmbTamanho.setSelectedItem(original.getTamanho()); txtQuantidadePorcao.setText(String.valueOf(original.getQuantidadePorcao()));
            cmbUnidadeMedida.setSelectedItem(original.getUnidadeMedida()); txtAjustePreco.setText(String.valueOf(original.getAjustePreco()));
        }
        observar(txtAjustePreco,this::atualizarPrecoFinal); atualizarPrecoFinal(); pack(); setMinimumSize(new Dimension(500,420)); setSize(500,Math.max(420,getHeight())); setLocationRelativeTo(parent);
    }
    private void atualizarPrecoFinal(){
        try { double v=precoBase+numero(txtAjustePreco.getText()); lblPrecoFinal.setText(Double.isFinite(v)&&v>0?"Preço final: "+moeda(v):"Preço inválido"); }
        catch(NumberFormatException e){lblPrecoFinal.setText("Preço final: —");}
    }
    private void salvar(){
        try{
            int id=Integer.parseInt(txtIdVariacao.getText().trim()); double qtd=numero(txtQuantidadePorcao.getText()); double ajuste=numero(txtAjustePreco.getText());
            if(id<=0 || qtd<=0 || cmbTamanho.getSelectedIndex()<=0 || cmbUnidadeMedida.getSelectedItem()==null || !Double.isFinite(precoBase+ajuste) || precoBase+ajuste<=0){erro(this,"Informe ID positivo, tamanho, porção positiva e preço final válido.");return;}
            resultado=new VariacaoProduto(id,(String)cmbTamanho.getSelectedItem(),qtd,(String)cmbUnidadeMedida.getSelectedItem(),ajuste);
            if(original!=null) resultado.setFichaReceita(original.getFichaReceita());
            dispose();
        }catch(NumberFormatException e){erro(this,"Informe ID inteiro, quantidade e ajuste numéricos válidos.");}
    }
    public VariacaoProduto getVariacao(){return resultado;}
}
