package cache;

import model.Product;

public class CacheEntry {

    private Product product;
    private long expiryTime;

    public CacheEntry(Product product,
                      long ttlMillis) {

        this.product = product;

        this.expiryTime =
                System.currentTimeMillis()
                        + ttlMillis;
    }

    public Product getProduct() {
        return product;
    }

    public boolean isExpired() {

        return System.currentTimeMillis()
                > expiryTime;
    }
}