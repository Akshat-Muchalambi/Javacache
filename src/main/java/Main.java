

import cache.ProductCache;
import model.Product;
import repsitory.ProductRepository;
import service.ProductService;
import util.CacheMonitor;

public class Main {

    public static void main(String[] args)
            throws Exception {

        ProductRepository repository =
                new ProductRepository();

        ProductCache cache =
                new ProductCache(3, 5000);

        ProductService service =
                new ProductService(
                        repository,
                        cache);

        service.addProduct(
                new Product(
                        1,
                        "Laptop",
                        50000,
                        "Electronics"));

        service.addProduct(
                new Product(
                        2,
                        "Phone",
                        25000,
                        "Electronics"));

        System.out.println(
                "\nVIEW PRODUCTS");

        System.out.println(
                service.viewProduct(1));

        System.out.println(
                service.viewProduct(2));

        System.out.println(
                "\nSEARCH PRODUCT");

        System.out.println(
                service.searchProduct(
                        "Laptop"));

        System.out.println(
                "\nUPDATE PRODUCT");

        service.updateProduct(
                new Product(
                        1,
                        "Gaming Laptop",
                        70000,
                        "Electronics"));

        System.out.println(
                service.viewProduct(1));

        System.out.println(
                "\nDELETE PRODUCT");

        service.deleteProduct(2);

        System.out.println(
                service.viewProduct(2));

        Thread.sleep(6000);

        System.out.println(
                "\nTTL DEMO");

        System.out.println(
                service.viewProduct(1));

        System.out.println(
                "\nMULTITHREADING DEMO");

        Runnable task = () -> {

            Product product =
                    service.viewProduct(1);

            System.out.println(
                    Thread.currentThread()
                            .getName()
                            + " -> "
                            + product);
        };

        for (int i = 1; i <= 5; i++) {

            new Thread(
                    task,
                    "User-" + i)
                    .start();
        }

        Thread.sleep(2000);

        CacheMonitor monitor =
                new CacheMonitor(
                        cache.getStatistics());

        monitor.displayStatistics();
    }
}