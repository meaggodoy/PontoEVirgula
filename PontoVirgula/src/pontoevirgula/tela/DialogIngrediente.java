package pontoevirgula.tela;

import java.awt.*;
import javax.swing.*;
import pontoevirgula.modelo.*;
import static pontoevirgula.tela.EstiloCafe.*;

final class DialogIngrediente extends JDialog {
    private final GerenciadorIngredientes gerenciador;
    private final Ingrediente original;
    private Ingrediente resultado;
    private final JTextField id=campo(), nome=campo(), custo=campo(), estoque=campo();
    private final JComboBox<String> unidade=combo(new String[]{"mL","L","g","kg","un","cm","m"});

    DialogIngrediente(Window owner, GerenciadorIngredientes gerenciador, Ingrediente original){
        super(owner,original==null?"Novo ingrediente":"Editar ingrediente",ModalityType.APPLICATION_MODAL);
        this.gerenciador=gerenciador; this.original=original; setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel p=painel(new BorderLayout(15,15)); p.setBorder(BorderFactory.createEmptyBorder(24,28,24,28));
        p.add(cabecalho(getTitle(),"Custo e estoque na unidade de medida selecionada."),BorderLayout.NORTH);
        JPanel form=painel(new GridBagLayout()); linha(form,0,"ID",id); linha(form,1,"Nome",nome); linha(form,2,"Unidade de medida",unidade); linha(form,3,"Custo por unidade (R$)",custo); linha(form,4,"Quantidade em estoque",estoque);
        p.add(form,BorderLayout.CENTER);
        JButton cancelar=botao("Cancelar",false), salvar=botao("Salvar",true); cancelar.addActionListener(e->dispose()); salvar.addActionListener(e->salvar()); p.add(acoes(cancelar,salvar),BorderLayout.SOUTH);
        if(original!=null){id.setText(String.valueOf(original.getIdIngrediente())); id.setEditable(false); nome.setText(original.getNome()); unidade.setSelectedItem(original.getUnidadeMedida()); unidade.setEnabled(false); custo.setText(String.valueOf(original.getCustoUnitario())); estoque.setText(String.valueOf(original.getQuantidadeEstoque()));}
        setContentPane(p); getRootPane().setDefaultButton(salvar); pack(); setSize(Math.max(510,getWidth()),Math.max(390,getHeight())); setLocationRelativeTo(owner);
    }
    private void salvar(){
        try{
            int codigo=Integer.parseInt(id.getText().trim()); double c=numero(custo.getText()), q=numero(estoque.getText()); String n=nome.getText().trim();
            if(codigo<=0||n.isEmpty()||c<0||q<0){erro(this,"Informe ID positivo, nome e valores não negativos.");return;}
            if(original==null){
                Ingrediente novo=new Ingrediente(codigo,n,(String)unidade.getSelectedItem(),c,q);
                if(!gerenciador.adicionarIngrediente(novo)){erro(this,"Já existe um ingrediente com esse ID.");return;} resultado=novo;
            }else{ original.setNome(n); original.setCustoUnitario(c); original.setQuantidadeEstoque(q); resultado=original; }
            dispose();
        }catch(NumberFormatException e){erro(this,"Informe ID inteiro, custo e estoque numéricos válidos.");}
    }
    Ingrediente getResultado(){return resultado;}
}
