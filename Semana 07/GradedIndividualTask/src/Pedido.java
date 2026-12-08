import java.util.ArrayList;
import java.time.LocalDateTime;

public class Pedido {
    private ArrayList<ItemPedido> itens;
    private LocalDateTime dataHora;
    private boolean finalizado;

    public Pedido() {
        itens = new ArrayList<>();
        finalizado = false;
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (finalizado || quantidade <= 0) {
            throw new IllegalArgumentException("Pedido ou quantidade inválida");
        }

        int quantidadeTotal = quantidade;

        for (ItemPedido item : itens) {
            if (item.getProduto() == produto) {
                quantidadeTotal += item.getQuantidade();
            }
        }

        if (quantidadeTotal > produto.getEstoque()) {
            throw new IllegalArgumentException("Estoque insuficiente");
        }

        itens.add(new ItemPedido(produto, quantidade));
    }

    public double calcularTotal() {
        double total = 0;

        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }

        return total;
    }

    public boolean finalizar(Pagamento pagamento) {
        if (finalizado || itens.isEmpty()
                || !pagamento.validar(calcularTotal())) {
            return false;
        }

        for (ItemPedido item : itens) {
            int quantidadeTotal = 0;

            for (ItemPedido outro : itens) {
                if (outro.getProduto() == item.getProduto()) {
                    quantidadeTotal += outro.getQuantidade();
                }
            }

            if (quantidadeTotal > item.getProduto().getEstoque()) {
                return false;
            }
        }

        for (ItemPedido item : itens) {
            Produto produto = item.getProduto();
            produto.setEstoque(produto.getEstoque()
                    - item.getQuantidade());
        }

        dataHora = LocalDateTime.now();
        finalizado = true;
        return true;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
}
