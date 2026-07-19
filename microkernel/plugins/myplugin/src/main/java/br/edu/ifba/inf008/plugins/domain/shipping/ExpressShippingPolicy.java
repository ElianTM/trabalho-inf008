package br.edu.ifba.inf008.plugins.domain.shipping;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.ShippingPolicy;

public class ExpressShippingPolicy implements ShippingPolicy {
    @Override
    public double calculateShippingCost(Order order) {
        return 60.0;
    }

    @Override
    public String getShippingName() {
        return "Express Shipping (.0)";
    }
    
    @Override
    public String toString() { return getShippingName(); }
}
