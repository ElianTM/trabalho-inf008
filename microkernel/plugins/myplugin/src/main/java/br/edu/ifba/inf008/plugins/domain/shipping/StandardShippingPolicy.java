package br.edu.ifba.inf008.plugins.domain.shipping;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.ShippingPolicy;

public class StandardShippingPolicy implements ShippingPolicy {
    @Override
    public double calculateShippingCost(Order order) {
        return 25.0; // Fixed flat rate
    }

    @Override
    public String getShippingName() {
        return "Standard Shipping (.0)";
    }
    
    @Override
    public String toString() { return getShippingName(); }
}
