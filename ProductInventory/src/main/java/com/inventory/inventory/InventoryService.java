package src.main.java.com.inventory.inventory;
import src.main.java.com.inventory.product.*;

interface BaseInterface {
    void insert(Product product);

    void update(Product product);

    void getDetails();
}

public class InventoryService implements BaseInterface {
    @Override
    public void insert(Product product) {
    }

    @Override
    public void update(Product product) {
    }

    @Override
    public void getDetails() {
    }

    void manageStock() {
    }

    void availableProducts() {
    }
}
