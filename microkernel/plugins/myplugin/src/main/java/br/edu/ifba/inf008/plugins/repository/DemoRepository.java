package br.edu.ifba.inf008.plugins.repository;

import br.edu.ifba.inf008.plugins.domain.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DemoRepository {

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        // Fallback demo data if DB is not running
        products.add(new Product(1L, "NB-IDEA-14", "IdeaBook 14 Laptop", "Portable laptop for programming classes", 3500.00, 8));
        products.add(new Product(2L, "MS-WIRE-01", "Wireless Mouse", "Ergonomic wireless mouse", 89.90, 30));
        products.add(new Product(3L, "KB-MECH-01", "Mechanical Keyboard", "Mechanical keyboard with ABNT2 layout", 299.90, 15));
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                "SELECT p.id, p.sku, p.name, p.description, p.unit_price, " +
                "COALESCE((SELECT SUM(CASE WHEN movement_type = 'INBOUND' THEN quantity WHEN movement_type = 'OUTBOUND' THEN -quantity ELSE 0 END) " +
                "FROM stock_movements WHERE product_id = p.id), 0) as stock " +
                "FROM products p WHERE p.active = TRUE");
             ResultSet rs = stmt.executeQuery()) {
            
            List<Product> dbProducts = new ArrayList<>();
            while (rs.next()) {
                dbProducts.add(new Product(
                        rs.getLong("id"),
                        rs.getString("sku"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("unit_price"),
                        rs.getInt("stock")
                ));
            }
            if (!dbProducts.isEmpty()) {
                return dbProducts;
            }
        } catch (Exception e) {
            System.err.println("Database connection failed. Using in-memory fallback. Error: " + e.getMessage());
        }
        return products;
    }
}
