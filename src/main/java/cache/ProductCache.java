package cache;

import java.util.Map;

import model.Product;
import repsitory.ProductRepository;

public class ProductCache {

    private final Map<Integer, CacheEntry> cache;

    private final CacheStatistics statistics;

    private final long ttlMillis;

    public ProductCache(int size,
                        long ttlMillis) {

        this.cache = new LRUCache<>(size);

        this.statistics =
                new CacheStatistics();

        this.ttlMillis = ttlMillis;
    }

    public synchronized Product get(
            int id,
            ProductRepository repository) {

        CacheEntry entry = cache.get(id);

        if (entry != null &&
                !entry.isExpired()) {

            statistics.recordHit();

            System.out.println("Cache Hit");

            return entry.getProduct();
        }

        statistics.recordMiss();

        System.out.println("Cache Miss");

        Product product =
                repository.getProduct(id);

        if (product != null) {

            cache.put(id,
                    new CacheEntry(
                            product,
                            ttlMillis));
        }

        return product;
    }

    public synchronized void put(
            Product product) {

        cache.put(product.getId(),
                new CacheEntry(
                        product,
                        ttlMillis));
    }

    public synchronized void remove(
            int id) {

        cache.remove(id);
    }

    public CacheStatistics getStatistics() {
        return statistics;
    }
}