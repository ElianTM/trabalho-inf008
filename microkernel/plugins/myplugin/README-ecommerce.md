# E-commerce Plugin

Este plugin implementa o trabalho prático INF008 utilizando a arquitetura Microkernel e JavaFX.

## Estrutura do Código
- `domain`: Contém as entidades principais (Product, Order, Cart) e as implementações polimórficas de Pagamento, Entrega e Desconto.
- `service`: `EcommerceService` centraliza o cálculo de totais, validação de exceções e baixa de estoque.
- `repository`: Integração simples via JDBC para obter a listagem de produtos com base no banco MariaDB (`ecommerce_inf008`).
- `ui`: Construção da interface em JavaFX e injeção do componente visual na classe Core (`MyPlugin.java`).

## Padrões Utilizados
- **Composição**: `Order` possui múltiplos `OrderItem`.
- **Polimorfismo e Interfaces**: Pagamentos e cálculos de taxas delegados a interfaces independentes (`Payable`, `ShippingPolicy`, `DiscountPolicy`).
- **Tratamento de Exceções**: Uso das exceções customizadas para evitar encerramento forçado da UI em casos de problemas de negócio.
