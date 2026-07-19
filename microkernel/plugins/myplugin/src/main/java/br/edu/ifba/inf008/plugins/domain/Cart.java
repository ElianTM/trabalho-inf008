package br.edu.ifba.inf008.plugins.domain;

import br.edu.ifba.inf008.plugins.exceptions.InsufficientStockException;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<OrderItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity) throws InsufficientStockException {
        if (quantity > product.getStockQuantity()) {
            throw new InsufficientStockException("Insufficient stock for product: " + product.getName() + ". Requested: " + quantity + ", Available: " + product.getStockQuantity());
        }
        
        for (OrderItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                throw new InsufficientStockException("Product already in cart.");
            }
        }
        
        items.add(new OrderItem(product, quantity));
    }

    public void removeProduct(Product product) {
        items.removeIf(item -> item.getProduct().getId().equals(product.getId()));
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
