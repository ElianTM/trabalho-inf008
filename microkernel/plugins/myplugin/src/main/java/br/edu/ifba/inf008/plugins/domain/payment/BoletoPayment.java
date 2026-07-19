package br.edu.ifba.inf008.plugins.domain.payment;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.Payable;
import br.edu.ifba.inf008.plugins.exceptions.InvalidPaymentException;

public class BoletoPayment implements Payable {
    @Override
    public boolean processPayment(Order order) throws InvalidPaymentException {
        if (order.getSubtotal() < 10.0) {
            throw new InvalidPaymentException("Boleto requires minimum amount of .0.");
        }
        return true; // Boleto generated
    }

    @Override
    public String getMethodName() {
        return "Boleto";
    }
    
    @Override
    public String toString() { return getMethodName(); }
}
