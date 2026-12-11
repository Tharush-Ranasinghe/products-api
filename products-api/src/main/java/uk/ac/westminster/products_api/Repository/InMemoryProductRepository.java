
package uk.ac.westminster.products_api.Repository;

import uk.ac.westminster.products_api.*;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryProductRepository
        implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();

    private Long nextId = 1L;

    public InMemoryProductRepository() {

        save(new DigitalProduct(
                null, "ebook", 89.99,
                "www.ebook.com", 67.69));

        save(new PhysicalProduct(
                null, "book", 42.0,
                0.78, "1.25"));
    }

    @Override
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId++);
        }

        store.put(product.getId(), product);

        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
