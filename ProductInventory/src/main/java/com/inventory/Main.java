package src.main.java.com.inventory;
import src.main.java.com.inventory.product.Product;

import java.math.BigDecimal;

import src.main.java.com.inventory.inventory.*;

public class Main {
    static void main(String[] args) {
        Product product = new Product(1L, "Product A", new BigDecimal("10.99"), 100, "Category A", true);
        InventoryService inventoryService = new InventoryService();
        inventoryService.insert(product);
        System.out.println("Product inserted: " + product.getName());
    }
}
