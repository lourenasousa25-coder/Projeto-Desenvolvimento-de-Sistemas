public class Pagamento {
    private String tipo;
    private double valorPago;

    public Pagamento(String tipo, double valorPago) {
        if (!tipo.equalsIgnoreCase("Dinheiro")
                && !tipo.equalsIgnoreCase("PIX")
                && !tipo.equalsIgnoreCase("Credito")
                && !tipo.equalsIgnoreCase("Debito")) {
            throw new IllegalArgumentException("Pagamento inválido");
        }

        this.tipo = tipo;
        this.valorPago = valorPago;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValorPago() {
        return valorPago;
    }

    public boolean validar(double total) {
        if (tipo.equalsIgnoreCase("Dinheiro")) {
            return valorPago >= total;
        }

        return Math.abs(valorPago - total) < 0.001;
    }

    public double calcularTroco(double total) {
        if (tipo.equalsIgnoreCase("Dinheiro") && validar(total)) {
            return valorPago - total;
        }

        return 0;
    }
}
