package pontoevirgula.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GerenciadorVendas {
    private final ArrayList<Venda> vendas;
    private int proximoId;

    public GerenciadorVendas() {
        this.vendas = new ArrayList<>();
        this.proximoId = 1;
    }

    public Venda criarVenda() {
        return new Venda(proximoId++);
    }

    public ArrayList<Venda> listarVendas() {
        return new ArrayList<>(vendas);
    }

    public Venda buscarVendaPorId(int idVenda) {
        for (Venda venda : vendas) {
            if (venda.getIdVenda() == idVenda) {
                return venda;
            }
        }

        return null;
    }

    private void calcularConsumoEstoque(
            Venda venda,
            Map<ProdutoLivro, Integer> livros,
            Map<Ingrediente, Double> ingredientes) {

        for (ItemVenda item : venda.getItens()) {
            Produto produto = item.getProduto();

            if (produto instanceof ProdutoLivro livro) {
                if (!livro.getStatus()) {
                    throw new IllegalStateException("Livro inativo: " + livro.getNome());
                }

                livros.merge(
                        livro,
                        item.getQuantidade(),
                        Math::addExact
                );
            } else if (produto instanceof ProdutoCafeteria cafe) {
                VariacaoProduto variacao = item.getVariacao();
                
                if (variacao == null || !cafe.getVariacoes().contains(variacao)) {
                    throw new IllegalStateException("Variação inválida: " + cafe.getNome());
                }

                FichaReceita ficha = variacao.getFichaReceita();

                if (ficha == null || ficha.getItens().isEmpty()) {
                    throw new IllegalStateException("Produto sem receita cadastrada: " + produto.getNome());
                }

                for (ItemFichaReceita itemReceita : ficha.getItens()) {
                    Ingrediente ingrediente = itemReceita.getIngrediente();

                    double quantidadeNecessaria = itemReceita.getQuantidadeUtilizada() * item.getQuantidade();

                    if (ingrediente == null || !Double.isFinite(quantidadeNecessaria) || quantidadeNecessaria <= 0) {
                        throw new IllegalStateException("Item de receita inválido!");
                    }

                    ingredientes.merge(
                            ingrediente,
                            quantidadeNecessaria,
                            Double::sum
                    );
                }
            } else {
                throw new IllegalArgumentException("Tipo de produto inválido!");
            }
        }
    }

    private void validarEstoque(
            Map<ProdutoLivro, Integer> livros,
            Map<Ingrediente, Double> ingredientes) {

        // Validar estoque dos livros
        for (Map.Entry<ProdutoLivro, Integer> entrada : livros.entrySet()) {
            ProdutoLivro livro = entrada.getKey();
            int quantidade = entrada.getValue();

            if (livro.getQuantidadeEstoque() < quantidade) {
                throw new IllegalStateException("Estoque insuficiente do livro: " + livro.getNome());
            }
        }

        // Validar estoque dos ingredientes
        for (Map.Entry<Ingrediente, Double> entrada : ingredientes.entrySet()) {
            Ingrediente ingrediente = entrada.getKey();
            double quantidade = entrada.getValue();

            if (!Double.isFinite(quantidade) || !Double.isFinite(ingrediente.getQuantidadeEstoque()) || ingrediente.getQuantidadeEstoque() < quantidade) {
                throw new IllegalStateException("Estoque insuficiente do ingrediente: " + ingrediente.getNome());
            }
        }
    }

    private void baixarEstoque(
        Map<ProdutoLivro, Integer> livros,
        Map<Ingrediente, Double> ingredientes) {

        // Baixa dos livros
        for (Map.Entry<ProdutoLivro, Integer> entrada : livros.entrySet()) {
            ProdutoLivro livro = entrada.getKey();

            livro.setQuantidadeEstoque(livro.getQuantidadeEstoque() - entrada.getValue());
        }

        // Baixa dos ingredientes
        for (Map.Entry<Ingrediente, Double> entrada : ingredientes.entrySet()) {
            Ingrediente ingrediente = entrada.getKey();
            ingrediente.setQuantidadeEstoque(ingrediente.getQuantidadeEstoque() - entrada.getValue());
        }
    }

    public void registrarVenda(Venda venda) {
        if (venda == null) {
            throw new IllegalArgumentException("Venda inválida!");
        }

        if (venda.isFinalizada()) {
            throw new IllegalStateException("Esta venda já foi finalizada!");
        }

        if (buscarVendaPorId(venda.getIdVenda()) != null) {
            throw new IllegalStateException("ID de venda já cadastrado!");
        }

        if (venda.getItens().isEmpty()) {
            throw new IllegalStateException("A venda não possui itens!");
        }

        if (venda.getFormaPagamento() == null) {
            throw new IllegalStateException("Informe a forma de pagamento!");
        }

        if (!Double.isFinite(venda.calcularTotal()) || venda.calcularTotal() <= 0) {
            throw new IllegalStateException("Valor total da venda inválido!");
        }

        Map<ProdutoLivro, Integer> livros = new HashMap<>();

        Map<Ingrediente, Double> ingredientes = new HashMap<>();

        calcularConsumoEstoque(venda, livros, ingredientes);

        validarEstoque(livros, ingredientes);

        baixarEstoque(livros, ingredientes);

        venda.finalizarVenda();

        vendas.add(venda);
    }
}