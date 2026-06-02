package service;

import model.Product;
import repsitory.ProductRepository;
import cache.ProductCache;

public class ProductService {

    private ProductRepository repository;
    private ProductCache cache;

    public ProductService(
            ProductRepository repository,
            ProductCache cache) {

        this.repository = repository;
        this.cache = cache;
    }

    public void addProduct(Product product) {

        repository.addProduct(product);

        cache.put(product);
    }

    public Product viewProduct(int id) {

        return cache.get(id,
                repository);
    }

    public void updateProduct(Product product) {

        repository.updateProduct(product);

        cache.put(product);
    }

    public void deleteProduct(int id) {

        repository.deleteProduct(id);

        cache.remove(id);
    }

    public Product searchProduct(
            String name) {

        return repository
                .searchProductByName(name);
    }
}