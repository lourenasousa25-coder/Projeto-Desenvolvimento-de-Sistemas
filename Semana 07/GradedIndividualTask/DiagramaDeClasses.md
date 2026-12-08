# Diagrama de Classes - Cantina Escolar

```mermaid
classDiagram

class Produto {
    -int codigo
    -String nome
    -String categoria
    -double preco
    -int estoque
    +getCodigo() int
    +getNome() String
    +getCategoria() String
    +getPreco() double
    +getEstoque() int
    +setPreco(double preco) void
    +setEstoque(int estoque) void
}

class ItemPedido {
    -Produto produto
    -int quantidade
    +getProduto() Produto
    +getQuantidade() int
    +calcularSubtotal() double
}

class Pedido {
    -ArrayList~ItemPedido~ itens
    -LocalDateTime dataHora
    -boolean finalizado
    +adicionarItem(Produto produto, int quantidade) void
    +calcularTotal() double
    +finalizar(Pagamento pagamento) boolean
    +getDataHora() LocalDateTime
}

class Pagamento {
    -String tipo
    -double valorPago
    +getTipo() String
    +getValorPago() double
    +validar(double total) boolean
    +calcularTroco(double total) double
}

Pedido "1" *-- "0..*" ItemPedido : contem
ItemPedido "0..*" --> "1" Produto : referencia
Pedido ..> Pagamento : utiliza
```
