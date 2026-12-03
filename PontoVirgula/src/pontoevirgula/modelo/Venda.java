package pontoevirgula.modelo;

import java.util.ArrayList;
import java.time.LocalDateTime;

public class Venda {
    private final int idVenda;
    private FormaPagamento formaPagamento;
    private boolean finalizada;
    private LocalDateTime dataHora;
    private final ArrayList<ItemVenda> itens;
    
    public Venda(int idVenda) {
        if (idVenda <= 0) {
            throw new IllegalArgumentException("ID inválido!");
        }

        this.idVenda = idVenda;
        this.itens = new ArrayList<>();
        this.finalizada = false;
    }
    
    public void adicionarItem(ItemVenda item) {
        if (finalizada) {
            throw new IllegalStateException("A venda já foi finalizada!");
        }

        if (item == null) {
            throw new IllegalArgumentException("Item inválido!");
        }

        itens.add(item);
    }

    public void removerItem(ItemVenda item) {
        if (finalizada) {
            throw new IllegalStateException("A venda já foi finalizada!");
        }

        itens.remove(item);
    }

    public double calcularTotal() {
        double total = 0;

        for (ItemVenda item : itens) {
            total += item.calcularSubtotal();
        }

        return total;
    }
    
    public int getIdVenda() {
        return idVenda;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        if (finalizada) {
            throw new IllegalStateException("A venda já foi finalizada!");
        }

        if (formaPagamento == null) {
            throw new IllegalArgumentException("Forma de pagamento inválida!");
        }

        this.formaPagamento = formaPagamento;
    }

    public boolean isFinalizada() {
        return finalizada;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public ArrayList<ItemVenda> getItens() {
        return new ArrayList<>(itens);
    }
    
    void finalizarVenda() {
        if (finalizada) {
            throw new IllegalStateException("A venda já foi finalizada!");
        }

        if (itens.isEmpty()) {
            throw new IllegalStateException("A venda não possui itens!");
        }

        if (formaPagamento == null) {
            throw new IllegalStateException("Informe a forma de pagamento!");
        }

        for (ItemVenda item : itens) {
            item.bloquear();
        }

        this.dataHora = LocalDateTime.now();
        this.finalizada = true;
    }
}
