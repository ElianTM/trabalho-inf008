package br.edu.ifba.inf008.plugins.domain.shipping;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.ShippingPolicy;

public class FreePickupShippingPolicy implements ShippingPolicy {
    @Override
    public double calculateShippingCost(Order order) {
        return 0.0;
    }

    @Override
    public String getShippingName() {
        return "Store Pickup (Free)";
    }
    
    @Override
    public String toString() { return getShippingName(); }
}
