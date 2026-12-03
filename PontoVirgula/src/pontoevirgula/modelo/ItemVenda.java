package pontoevirgula.modelo;

public class ItemVenda {
    private final Produto produto;
    private final VariacaoProduto variacao;
    private int quantidade;
    private final double precoUnitario;
    
    public ItemVenda(Produto produto, VariacaoProduto variacao, int quantidade) {
        this.produto = produto;
        this.variacao = variacao;
        this.quantidade = quantidade;
        
        if (produto instanceof ProdutoCafeteria) {
            this.precoUnitario = produto.getPreco();
        } else {
            this.precoUnitario = produto.getPreco();
        }
    }
}
