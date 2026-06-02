package repsitory;

import java.util.concurrent.ConcurrentHashMap;
import model.Product;

public class ProductRepository {

    private final ConcurrentHashMap<Integer, Product> database =
            new ConcurrentHashMap<>();

    public void addProduct(Product product) {
        database.put(product.getId(), product);
    }

    public Product getProduct(int id) {

        simulateDatabaseDelay();

        return database.get(id);
    }

    public void updateProduct(Product product) {
        database.put(product.getId(), product);
    }

    public void deleteProduct(int id) {
        database.remove(id);
    }

    public Product searchProductByName(String name) {

        for (Product product : database.values()) {

            if (product.getName()
                    .equalsIgnoreCase(name)) {

                return product;
            }
        }

        return null;
    }

    private void simulateDatabaseDelay() {

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}