package br.edu.ifba.inf008.plugins.domain.discount;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.DiscountPolicy;

public class CouponDiscountPolicy implements DiscountPolicy {
    private double discountPercentage;

    public CouponDiscountPolicy(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculateDiscount(Order order) {
        return order.getSubtotal() * (discountPercentage / 100.0);
    }

    @Override
    public String getDiscountName() {
        return "Coupon (" + discountPercentage + "%)";
    }
    
    @Override
    public String toString() { return getDiscountName(); }
}
