package br.edu.ifba.inf008.plugins.domain.payment;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.Payable;
import br.edu.ifba.inf008.plugins.exceptions.InvalidPaymentException;

public class PixPayment implements Payable {
    @Override
    public boolean processPayment(Order order) throws InvalidPaymentException {
        // Simulates PIX rules
        if (order.getSubtotal() <= 0) {
            throw new InvalidPaymentException("Invalid amount for PIX.");
        }
        return true;
    }

    @Override
    public String getMethodName() {
        return "PIX";
    }
    
    @Override
    public String toString() { return getMethodName(); }
}
