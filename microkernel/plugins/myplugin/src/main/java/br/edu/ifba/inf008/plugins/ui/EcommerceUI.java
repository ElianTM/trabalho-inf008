package br.edu.ifba.inf008.plugins.ui;

import br.edu.ifba.inf008.plugins.domain.Cart;
import br.edu.ifba.inf008.plugins.domain.Order;
import br.edu.ifba.inf008.plugins.domain.OrderItem;
import br.edu.ifba.inf008.plugins.domain.Product;
import br.edu.ifba.inf008.plugins.domain.discount.CouponDiscountPolicy;
import br.edu.ifba.inf008.plugins.domain.discount.StudentDiscountPolicy;
import br.edu.ifba.inf008.plugins.domain.interfaces.DiscountPolicy;
import br.edu.ifba.inf008.plugins.domain.interfaces.Payable;
import br.edu.ifba.inf008.plugins.domain.interfaces.ShippingPolicy;
import br.edu.ifba.inf008.plugins.domain.payment.BoletoPayment;
import br.edu.ifba.inf008.plugins.domain.payment.CreditCardPayment;
import br.edu.ifba.inf008.plugins.domain.payment.PixPayment;
import br.edu.ifba.inf008.plugins.domain.shipping.ExpressShippingPolicy;
import br.edu.ifba.inf008.plugins.domain.shipping.FreePickupShippingPolicy;
import br.edu.ifba.inf008.plugins.domain.shipping.StandardShippingPolicy;
import br.edu.ifba.inf008.plugins.exceptions.InsufficientStockException;
import br.edu.ifba.inf008.plugins.exceptions.InvalidPaymentException;
import br.edu.ifba.inf008.plugins.repository.DemoRepository;
import br.edu.ifba.inf008.plugins.service.EcommerceService;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

public class EcommerceUI {

    private Cart cart = new Cart();
    private EcommerceService service = new EcommerceService();
    private DemoRepository repo = new DemoRepository();
    
    private ListView<Product> productListView;
    private ListView<String> cartListView;
    private Label totalLabel;
    private ComboBox<DiscountPolicy> discountCombo;
    private ComboBox<ShippingPolicy> shippingCombo;
    private ComboBox<Payable> paymentCombo;

    public Node getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        Label title = new Label("E-Commerce Shop");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Products
        List<Product> products = repo.getAllProducts();
        productListView = new ListView<>(FXCollections.observableArrayList(products));
        productListView.setPrefHeight(150);

        Button btnAdd = new Button("Add to Cart");
        btnAdd.setOnAction(e -> handleAddToCart());

        // Cart
        cartListView = new ListView<>();
        cartListView.setPrefHeight(100);
        
        // Policies
        discountCombo = new ComboBox<>(FXCollections.observableArrayList(
            null, new CouponDiscountPolicy(10), new StudentDiscountPolicy()
        ));
        discountCombo.setPromptText("Select Discount");
        
        shippingCombo = new ComboBox<>(FXCollections.observableArrayList(
            new StandardShippingPolicy(), new ExpressShippingPolicy(), new FreePickupShippingPolicy()
        ));
        shippingCombo.getSelectionModel().selectFirst();
        
        paymentCombo = new ComboBox<>(FXCollections.observableArrayList(
            new CreditCardPayment(), new PixPayment(), new BoletoPayment()
        ));
        paymentCombo.getSelectionModel().selectFirst();

        // Calculate and Checkout
        Button btnCalculate = new Button("Update Total");
        btnCalculate.setOnAction(e -> updateTotal());
        
        totalLabel = new Label("Total: $0.00");
        totalLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Button btnCheckout = new Button("Checkout");
        btnCheckout.setOnAction(e -> handleCheckout());

        HBox combos = new HBox(10, discountCombo, shippingCombo, paymentCombo);
        HBox actions = new HBox(10, btnCalculate, btnCheckout, totalLabel);

        root.getChildren().addAll(
            title, 
            new Label("Available Products:"), productListView, btnAdd,
            new Label("Cart:"), cartListView,
            new Label("Checkout Options:"), combos,
            actions
        );

        return root;
    }

    private void handleAddToCart() {
        Product selected = productListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a product.");
            return;
        }

        try {
            // Simplified: Add 1 unit per click
            cart.addProduct(selected, 1);
            updateCartView();
            updateTotal();
        } catch (InsufficientStockException ex) {
            showAlert(Alert.AlertType.ERROR, "Stock Error", ex.getMessage());
        }
    }

    private void updateCartView() {
        cartListView.getItems().clear();
        for (OrderItem item : cart.getItems()) {
            cartListView.getItems().add(item.getQuantity() + "x " + item.getProduct().getName() + " = $" + item.getSubtotal());
        }
    }

    private void updateTotal() {
        double total = service.calculateTotal(cart, discountCombo.getValue(), shippingCombo.getValue());
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    private void handleCheckout() {
        if (cart.getItems().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Cart is empty.");
            return;
        }

        try {
            Order order = service.checkout(cart, discountCombo.getValue(), shippingCombo.getValue(), paymentCombo.getValue());
            showAlert(Alert.AlertType.INFORMATION, "Success", "Order successful! Status: " + order.getStatus());
            // Clear cart
            cart = new Cart();
            updateCartView();
            updateTotal();
        } catch (InvalidPaymentException ex) {
            showAlert(Alert.AlertType.ERROR, "Payment Error", ex.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
