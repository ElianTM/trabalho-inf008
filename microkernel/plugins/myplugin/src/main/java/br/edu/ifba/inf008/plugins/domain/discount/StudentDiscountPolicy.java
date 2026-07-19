package br.edu.ifba.inf008.plugins.domain.discount;

import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.interfaces.DiscountPolicy;

public class StudentDiscountPolicy implements DiscountPolicy {
    @Override
    public double calculateDiscount(Order order) {
        return order.getSubtotal() * 0.15; // 15% student discount
    }

    @Override
    public String getDiscountName() {
        return "Student Discount (15%)";
    }
    
    @Override
    public String toString() { return getDiscountName(); }
}
