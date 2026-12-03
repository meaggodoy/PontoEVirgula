package pontoevirgula.modelo;

public class ItemVenda {

    private final Produto produto;
    private final VariacaoProduto variacao;
    private int quantidade;
    private final double precoUnitario;
    private boolean bloqueado = false;

    public ItemVenda(Produto produto, VariacaoProduto variacao, int quantidade) {

        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido!");
        }

        if (produto instanceof ProdutoCafeteria cafe) {
            if (variacao == null || !cafe.getVariacoes().contains(variacao)) {
                throw new IllegalArgumentException("Selecione uma variação válida!");
            }
        } else if (variacao != null) {
            throw new IllegalArgumentException("Este produto não possui variações!");
        }

        this.produto = produto;
        this.variacao = variacao;

        setQuantidade(quantidade);

        if (variacao != null) {
            this.precoUnitario = variacao.calcularPrecoFinal(produto.getPreco());
        } else {
            this.precoUnitario = produto.getPreco();
        }

        if (!Double.isFinite(precoUnitario) || precoUnitario <= 0) {
            throw new IllegalArgumentException("Preço inválido!");
        }
    }
    
    void bloquear() {
        this.bloqueado = true;
    }

    public Produto getProduto() {
        return produto;
    }

    public VariacaoProduto getVariacao() {
        return variacao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (bloqueado) {
            throw new IllegalStateException(
                    "O item pertence a uma venda finalizada!");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser positiva!");
        }

        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public double calcularSubtotal() {
        return precoUnitario * quantidade;
    }
}