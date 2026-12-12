package src.main.java.com.inventory.product;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private String name;
    private BigDecimal price;
    private int quantity;
    private String category;
    private boolean active;

    public Product(Long id, String name, BigDecimal price, int quantity, String category, boolean active) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.active = active;
    }

    public String getName() {
        return this.name;
    }
}
