package br.edu.ifba.inf008.plugins.domain;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items;
    private String status;

    public Order() {
        this.items = new ArrayList<>();
        this.status = "PENDING";
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getSubtotal() {
        return items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
