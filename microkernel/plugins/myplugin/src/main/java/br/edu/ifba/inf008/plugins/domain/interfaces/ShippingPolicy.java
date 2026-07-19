package br.edu.ifba.inf008.plugins.domain.interfaces;

import br.edu.ifba.inf008.plugins.domain.Order;

public interface ShippingPolicy {
    double calculateShippingCost(Order order);
    String getShippingName();
}
