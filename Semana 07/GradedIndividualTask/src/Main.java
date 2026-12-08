public class Main {
    public static void main(String[] args) {

        Produto pastel = new Produto(
                1, "Pastel", "Salgado", 7.00, 20);

        Produto suco = new Produto(
                2, "Suco de laranja", "Bebida", 4.50, 15);

        Pedido pedido = new Pedido();

        pedido.adicionarItem(pastel, 2);
        pedido.adicionarItem(suco, 1);

        double total = pedido.calcularTotal();

        Pagamento pagamento = new Pagamento("Dinheiro", 20.00);

        if (pedido.finalizar(pagamento)) {
            System.out.println("=== CANTINA ESCOLAR ===");
            System.out.println("Venda realizada com sucesso!");
            System.out.println("2x Pastel");
            System.out.println("1x Suco de laranja");

            System.out.printf("Total: R$ %.2f%n", total);
            System.out.println("Pagamento: " + pagamento.getTipo());

            System.out.printf("Valor pago: R$ %.2f%n",
                    pagamento.getValorPago());

            System.out.printf("Troco: R$ %.2f%n",
                    pagamento.calcularTroco(total));

            System.out.println("Data: " + pedido.getDataHora());

            System.out.println("Estoque de pastel: "
                    + pastel.getEstoque());

            System.out.println("Estoque de suco: "
                    + suco.getEstoque());
        } else {
            System.out.println("Não foi possível finalizar a venda.");
        }
    }
}
