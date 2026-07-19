package br.edu.ifba.inf008.plugins.domain.interfaces;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.exceptions.InvalidPaymentException;

public interface Payable {
    boolean processPayment(Order order) throws InvalidPaymentException;
    String getMethodName();
}
