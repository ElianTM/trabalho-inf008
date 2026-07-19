package br.edu.ifba.inf008.plugins.domain.interfaces;

import br.edu.ifba.inf008.plugins.domain.Order;

public interface DiscountPolicy {
    double calculateDiscount(Order order);
    String getDiscountName();
}
