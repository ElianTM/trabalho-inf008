package br.edu.ifba.inf008.plugins.domain;

public class Product {
    private Long id;
    private String code;
    private String name;
    private String description;
    private double unitPrice;
    private int stockQuantity;

    public Product(Long id, String code, String name, String description, double unitPrice, int stockQuantity) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getUnitPrice() { return unitPrice; }
    public int getStockQuantity() { return stockQuantity; }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return name + " - $" + unitPrice + " (Stock: " + stockQuantity + ")";
    }
}
