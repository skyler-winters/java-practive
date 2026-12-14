package com.inventory.inventory;

import com.inventory.product.Product;
import java.util.List;

interface InventoryOptions {
    void insert(Product product);

    void update(Product product);

    Product getProductDetails(Long productId);

    List<Product> getAllProducts();

    void manageStock(Long productId, int quantity);
}
