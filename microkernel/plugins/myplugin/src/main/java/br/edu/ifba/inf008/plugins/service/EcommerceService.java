package br.edu.ifba.inf008.plugins.service;

import br.edu.ifba.inf008.plugins.domain.Cart;
import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.OrderItem;
import br.edu.ifba.inf008.plugins.domain.Product;
import br.edu.ifba.inf008.plugins.domain.interfaces.DiscountPolicy;
import br.edu.ifba.inf008.plugins.domain.interfaces.Payable;
import br.edu.ifba.inf008.plugins.domain.interfaces.ShippingPolicy;
import br.edu.ifba.inf008.plugins.exceptions.InvalidPaymentException;

public class EcommerceService {

    public Order checkout(Cart cart, DiscountPolicy discountPolicy, ShippingPolicy shippingPolicy, Payable paymentMethod) throws InvalidPaymentException {
        // Create an order from the cart
        Order order = new Order();
        for (OrderItem item : cart.getItems()) {
            order.addItem(item);
        }

        // Verify payment
        boolean paymentSuccess = paymentMethod.processPayment(order);
        if (!paymentSuccess) {
            order.setStatus("PAYMENT_FAILED");
            throw new InvalidPaymentException("Payment failed via " + paymentMethod.getMethodName());
        }

        // Payment successful, update stock
        order.setStatus("PAID");
        updateStock(order);

        return order;
    }

    private void updateStock(Order order) {
        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
        }
    }

    public double calculateTotal(Cart cart, DiscountPolicy discountPolicy, ShippingPolicy shippingPolicy) {
        Order tempOrder = new Order();
        for (OrderItem item : cart.getItems()) {
            tempOrder.addItem(item);
        }
        double subtotal = tempOrder.getSubtotal();
        double discount = discountPolicy != null ? discountPolicy.calculateDiscount(tempOrder) : 0.0;
        double shipping = shippingPolicy != null ? shippingPolicy.calculateShippingCost(tempOrder) : 0.0;
        return subtotal - discount + shipping;
    }
}
