// Product structure
// Every product should contain:

// Field	Type	    Description
// -----    ----        ------------
// id	    Long	    Unique product ID
// name	    String	    Product name
// price	BigDecimal	Product price
// quantity	int	        Available stock
// category	String	    Product category
// active	boolean	    Whether product is active

// rules:
// 1. Product ID must be unique.
// 2. Product name cannot be empty.
// 3. Product price must be greater than zero.
// 4. Quantity cannot be negative.
// 5. Stock cannot be decreased below zero.
// 6. Inactive products should not be available for purchase.
// 7. Updating stock should not accidentally modify other product details.

import java.math.BigDecimal;

interface InventoryInterface {
    void createProduct(String name, BigDecimal price, int quantity, String category, boolean active);

    void updateProduct(Long id, String name, BigDecimal price, int quantity, String category, boolean active);

    void updateStock(String type, int quantity);

    void getDetails();

    void availableProducts();
}

public class Practice {
    private Long id;
    private String name;
    private BigDecimal price;
    private int quantity;
    private String category;
    private boolean active;
}

class Inventory implements InventoryInterface {
    @Override
    public void createProduct(String name, BigDecimal price, int quantity, String category, boolean active) {
    }

    @Override
    public void updateProduct(Long id, String name, BigDecimal price, int quantity, String category, boolean active) {
    }

    @Override
    public void updateStock(String type, int quantity) {
    }

    @Override
    public Product getDetails() {
    }

    @Override
    public List<Product> availableProducts() {
    }
}