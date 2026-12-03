package pontoevirgula.modelo;

public class TesteVenda {

    public static void main(String[] args) {

        GerenciadorVendas gerenciador =
                new GerenciadorVendas();

        // Criar ingrediente
        Ingrediente leite = new Ingrediente(
                1, "Leite integral", "mL", 0.005, 5000);

        // Criar ficha de receita
        FichaReceita ficha = new FichaReceita(1);

        ficha.adicionarItem(
                new ItemFichaReceita(leite, 150));

        // Criar variação
        VariacaoProduto variacao = new VariacaoProduto(
                1, "Médio", 200, "mL", 0);

        variacao.setFichaReceita(ficha);

        // Criar produto
        ProdutoCafeteria cappuccino = new ProdutoCafeteria(
                "CAF001",
                "Cappuccino",
                12,
                "Bebida",
                "Cafés");

        cappuccino.adicionarVariacao(variacao);

        // Criar venda
        Venda venda = gerenciador.criarVenda();

        venda.adicionarItem(
                new ItemVenda(cappuccino, variacao, 2));

        venda.setFormaPagamento(FormaPagamento.PIX);

        System.out.println("Estoque antes: "
                + leite.getQuantidadeEstoque());

        // Registrar venda
        gerenciador.registrarVenda(venda);

        System.out.println("ID: " + venda.getIdVenda());

        System.out.printf("Total: R$ %.2f%n",
                venda.calcularTotal());

        System.out.println("Estoque depois: "
                + leite.getQuantidadeEstoque());

        System.out.println("Finalizada: "
                + venda.isFinalizada());

        System.out.println("Vendas registradas: "
                + gerenciador.listarVendas().size());
        
        System.out.println("\n--- TESTE 2: VENDA DE LIVRO ---");

        ProdutoLivro livro = new ProdutoLivro(
                "LIV001",
                "Dom Casmurro",
                39.90,
                10,
                "9780000000001",
                "Sinopse de teste",
                "Romance",
                "Machado de Assis",
                "Editora Teste",
                1,
                "Português",
                true
        );

        Venda venda2 = gerenciador.criarVenda();

        venda2.adicionarItem(new ItemVenda(livro, null, 3));
        venda2.setFormaPagamento(FormaPagamento.CREDITO);

        gerenciador.registrarVenda(venda2);

        System.out.println("ID: " + venda2.getIdVenda());
        System.out.printf("Total: R$ %.2f%n", venda2.calcularTotal());
        System.out.println("Estoque do livro: " + livro.getQuantidadeEstoque());
        System.out.println("Finalizada: " + venda2.isFinalizada());
        
        System.out.println("\n--- TESTE 3: VENDA MISTA ---");

        Venda venda3 = gerenciador.criarVenda();

        venda3.adicionarItem(new ItemVenda(livro, null, 2));

        venda3.adicionarItem(
                new ItemVenda(cappuccino, variacao, 3));

        venda3.setFormaPagamento(FormaPagamento.PIX);

        gerenciador.registrarVenda(venda3);

        System.out.println("ID: " + venda3.getIdVenda());
        System.out.printf("Total: R$ %.2f%n", venda3.calcularTotal());
        System.out.println("Estoque do livro: " + livro.getQuantidadeEstoque());
        System.out.println("Estoque do leite: " + leite.getQuantidadeEstoque());
        System.out.println("Finalizada: " + venda3.isFinalizada());
        
        System.out.println("\n--- TESTE 4: ESTOQUE INSUFICIENTE ---");

        Venda venda4 = gerenciador.criarVenda();

        venda4.adicionarItem(new ItemVenda(livro, null, 1));

        venda4.adicionarItem(
                new ItemVenda(cappuccino, variacao, 30));

        venda4.setFormaPagamento(FormaPagamento.DINHEIRO);

        try {
            gerenciador.registrarVenda(venda4);
            System.out.println("ERRO: a venda não deveria ser registrada!");

        } catch (IllegalStateException e) {
            System.out.println("Venda bloqueada: " + e.getMessage());
        }

        System.out.println("Estoque do livro: " + livro.getQuantidadeEstoque());
        System.out.println("Estoque do leite: " + leite.getQuantidadeEstoque());
        System.out.println("Finalizada: " + venda4.isFinalizada());
        System.out.println("Vendas registradas: " + gerenciador.listarVendas().size());
    }
}