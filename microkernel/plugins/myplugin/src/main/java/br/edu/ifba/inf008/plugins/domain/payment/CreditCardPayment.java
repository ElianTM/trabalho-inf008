package br.edu.ifba.inf008.plugins.domain.payment;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.Payable;
import br.edu.ifba.inf008.plugins.exceptions.InvalidPaymentException;

public class CreditCardPayment implements Payable {
    @Override
    public boolean processPayment(Order order) throws InvalidPaymentException {
        // Simulates credit card rules
        if (order.getSubtotal() <= 0) {
            throw new InvalidPaymentException("Order amount must be greater than zero for credit card.");
        }
        return true;
    }

    @Override
    public String getMethodName() {
        return "Credit Card";
    }
    
    @Override
    public String toString() { return getMethodName(); }
}
