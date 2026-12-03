package pontoevirgula.dados;

import pontoevirgula.modelo.*;

/** Dados fictícios de demonstração, carregados uma vez ao iniciar. */
public final class DadosIniciais {
    private DadosIniciais() {}

    public static void carregar(GerenciadorProdutos produtos, GerenciadorIngredientes ingredientes) {
        Object[][] insumos = {
            {1,"Leite integral","mL",0.005,5000.0}, {2,"Café","g",0.050,2000.0},
            {3,"Chocolate em pó","g",0.030,1500.0}, {4,"Açúcar","g",0.005,2000.0},
            {5,"Farinha de trigo","g",0.006,5000.0}, {6,"Manteiga","g",0.045,1000.0},
            {7,"Ovo","un",0.90,30.0}, {8,"Chocolate em barra","g",0.060,1000.0},
            {9,"Canela","g",0.080,200.0}, {10,"Creme de leite","mL",0.018,2000.0},
            {11,"Água","mL",0.001,10000.0}, {12,"Fermento","g",0.040,300.0},
            {13,"Sal","g",0.003,500.0}, {14,"Baunilha","mL",0.12,100.0},
            {15,"Gelo","g",0.002,3000.0}, {16,"Chá preto","g",0.09,200.0},
            {17,"Limão","un",0.80,30.0}, {18,"Queijo","g",0.055,1000.0},
            {19,"Polvilho","g",0.012,2000.0}, {20,"Óleo","mL",0.012,1000.0}
        };
        for (Object[] i : insumos) {
            ingredientes.adicionarIngrediente(new Ingrediente((Integer)i[0],(String)i[1],(String)i[2],(Double)i[3],(Double)i[4]));
        }
        livro(produtos,1,"Dom Casmurro","Machado de Assis",39.90,10,"Romance",true);
        livro(produtos,2,"A Biblioteca da Meia-Noite","Matt Haig",49.90,8,"Ficção",true);
        livro(produtos,3,"1984","George Orwell",34.90,15,"Distopia",true);
        livro(produtos,4,"A Metamorfose","Franz Kafka",29.90,5,"Ficção",true);
        livro(produtos,5,"O Pequeno Príncipe","Antoine de Saint-Exupéry",32.90,12,"Fábula",true);
        livro(produtos,6,"O Cortiço","Aluísio Azevedo",29.90,0,"Romance",true);
        livro(produtos,7,"Memórias Póstumas de Brás Cubas","Machado de Assis",35.90,6,"Romance",true);
        livro(produtos,8,"Orgulho e Preconceito","Jane Austen",42.90,7,"Romance",true);
        livro(produtos,9,"Frankenstein","Mary Shelley",39.90,4,"Terror",true);
        livro(produtos,10,"A Revolução dos Bichos","George Orwell",29.90,9,"Sátira",true);
        livro(produtos,11,"Persuasão","Jane Austen",36.90,3,"Romance",true);
        livro(produtos,12,"O Alienista","Machado de Assis",24.90,11,"Conto",true);
        livro(produtos,13,"Capitães da Areia","Jorge Amado",44.90,5,"Romance",true);
        livro(produtos,14,"A Hora da Estrela","Clarice Lispector",39.90,6,"Romance",true);
        livro(produtos,15,"O Processo","Franz Kafka",42.90,2,"Ficção",false);

        ProdutoCafeteria c = cafe(1,"Cappuccino",12,"Bebida","Cafés");
        variacao(c,ingredientes,1,"Pequeno",150,"mL",-4,new int[]{1,2,3},new double[]{112.5,13.5,15});
        variacao(c,ingredientes,2,"Médio",200,"mL",0,new int[]{1,2,3},new double[]{150,18,20});
        variacao(c,ingredientes,3,"Grande",300,"mL",3,new int[]{1,2,3},new double[]{225,27,30});
        produtos.adicionarProduto(c);
        c = cafe(2,"Espresso",6,"Bebida","Cafés");
        variacao(c,ingredientes,4,"Pequeno",30,"mL",0,new int[]{2,11},new double[]{9,30});
        variacao(c,ingredientes,5,"Grande",60,"mL",3,new int[]{2,11},new double[]{18,60}); produtos.adicionarProduto(c);
        c = cafe(3,"Chocolate quente",14,"Bebida","Chocolates");
        variacao(c,ingredientes,6,"Médio",200,"mL",0,new int[]{1,3,4},new double[]{180,25,8});
        variacao(c,ingredientes,7,"Grande",300,"mL",4,new int[]{1,3,4},new double[]{270,37.5,12}); produtos.adicionarProduto(c);
        c = cafe(4,"Café gelado",15,"Bebida","Cafés");
        variacao(c,ingredientes,8,"Único",300,"mL",0,new int[]{1,2,15,4},new double[]{150,18,100,10}); produtos.adicionarProduto(c);
        c = cafe(5,"Brownie",10,"Alimento","Doces");
        variacao(c,ingredientes,9,"Único",80,"g",0,new int[]{5,6,7,8,4},new double[]{15,15,0.25,20,15}); produtos.adicionarProduto(c);
        c = cafe(6,"Croissant",9,"Alimento","Salgados");
        variacao(c,ingredientes,10,"Único",75,"g",0,new int[]{5,6,1,12,13},new double[]{40,20,15,2,1}); produtos.adicionarProduto(c);
        c = cafe(7,"Bolo de chocolate",14,"Alimento","Bolos");
        variacao(c,ingredientes,11,"Único",120,"g",0,new int[]{5,3,4,7,20,12,1},new double[]{30,15,25,0.4,10,2,30}); produtos.adicionarProduto(c);
        c = cafe(8,"Chá preto",7,"Bebida","Chás");
        variacao(c,ingredientes,12,"Único",200,"mL",0,new int[]{16,11},new double[]{3,200}); produtos.adicionarProduto(c);
        c = cafe(9,"Limonada",10,"Bebida","Sucos");
        variacao(c,ingredientes,13,"Único",300,"mL",0,new int[]{17,11,4,15},new double[]{2,200,15,50}); produtos.adicionarProduto(c);
        c = cafe(10,"Pão de queijo",6,"Alimento","Salgados");
        variacao(c,ingredientes,14,"Único",60,"g",0,new int[]{19,18,1,7,20,13},new double[]{25,20,10,0.2,5,1}); produtos.adicionarProduto(c);
        c = cafe(11,"Latte",13,"Bebida","Cafés");
        variacao(c,ingredientes,15,"Médio",200,"mL",0,new int[]{1,2,11},new double[]{170,9,30});
        variacao(c,ingredientes,16,"Grande",300,"mL",3,new int[]{1,2,11},new double[]{255,13.5,45}); produtos.adicionarProduto(c);
        c = cafe(12,"Mocha",16,"Bebida","Cafés");
        variacao(c,ingredientes,17,"Único",250,"mL",0,new int[]{1,2,8,10},new double[]{180,18,20,30}); produtos.adicionarProduto(c);
    }

    private static void livro(GerenciadorProdutos g,int id,String titulo,String autor,double preco,int estoque,String genero,boolean ativo) {
        // ISBN e editora em branco: não vinculamos os exemplos a edições comerciais reais.
        g.adicionarProduto(new ProdutoLivro(String.format("LIV%03d",id),titulo,preco,estoque,"","",genero,autor,"",1,"Português",ativo));
    }
    private static ProdutoCafeteria cafe(int id,String nome,double preco,String categoria,String subcategoria) {
        return new ProdutoCafeteria(String.format("CAF%03d",id),nome,preco,categoria,subcategoria);
    }
    private static void variacao(ProdutoCafeteria produto,GerenciadorIngredientes ingredientes,int id,String tamanho,double quantidade,String unidade,double ajuste,int[] ids,double[] quantidades) {
        VariacaoProduto v = new VariacaoProduto(id,tamanho,quantidade,unidade,ajuste);
        FichaReceita ficha = new FichaReceita(id);
        for(int i=0;i<ids.length;i++) {
            Ingrediente ingrediente = ingredientes.buscarPorId(ids[i]);
            if(ingrediente == null) throw new IllegalStateException("Ingrediente ausente: " + ids[i]);
            ficha.adicionarItem(new ItemFichaReceita(ingrediente,quantidades[i]));
        }
        v.setFichaReceita(ficha);
        produto.adicionarVariacao(v);
    }
}
