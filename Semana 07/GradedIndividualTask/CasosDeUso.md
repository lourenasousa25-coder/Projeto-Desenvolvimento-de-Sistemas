# Casos de Uso - Cantina Escolar

## 1. Atores do sistema

- Cliente
- Atendente
- Gerente

## 2. Lista de casos de uso

### Cliente
- Consultar cardápio.
- Escolher produtos e quantidades.
- Realizar pagamento.

### Atendente
- Registrar pedido.
- Receber pagamento.
- Emitir comprovante.

### Gerente
- Cadastrar produtos.
- Alterar preços.
- Atualizar estoque.
- Remover produtos.
- Consultar vendas.

## 3. Caso de uso: Registrar pedido

Objetivo: Registrar os produtos escolhidos pelo cliente.

Atores: Cliente e atendente.

### Fluxo principal
1. O cliente escolhe os produtos.
2. O atendente informa as quantidades.
3. O sistema verifica o estoque.
4. Os produtos são adicionados ao pedido.
5. O sistema calcula o valor total.

### Fluxo alternativo
- Caso não exista estoque suficiente, o sistema
  impede a inclusão do produto.
- Caso a quantidade seja inválida, o sistema
  informa o erro.

## 4. Caso de uso: Finalizar venda

Objetivo: Confirmar o pagamento e concluir a venda.

Atores: Cliente e atendente.

### Fluxo principal
1. O sistema apresenta o total do pedido.
2. O cliente escolhe a forma de pagamento.
3. O atendente informa o valor recebido.
4. O sistema valida o pagamento.
5. O sistema calcula o troco, quando necessário.
6. O estoque é atualizado.
7. A data e a hora da venda são registradas.
8. O comprovante é apresentado.

### Fluxo alternativo
- Se o pagamento for insuficiente, a venda
  não será finalizada.
- Se o pedido estiver vazio, a venda será recusada.
- Se o estoque for insuficiente, a venda
  não será concluída.
