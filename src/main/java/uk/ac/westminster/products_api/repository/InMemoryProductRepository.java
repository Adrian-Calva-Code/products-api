package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    // Keyed by id, so findById and delete are one line each
// instead of a loop.
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    // The seed data lives here now, not in the service.
// Passing null as the id lets save() assign it.
    public InMemoryProductRepository() {
        save(new DigitalProduct(null, "E-book", 9.99, "/dl/1", 4.2));
        save(new PhysicalProduct(null, "Monitor", 249.99, 5.4, "60x40"));
    }

    @Override
    public Product save(Product product) {
// Assign an id ONLY if there is not one already:
// no id means insert, an existing id means update.
        if (product.getId() == null) {
            product.setId(nextId++);
        }
// Assign first, then store — otherwise the key is null.
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
// A copy, so callers cannot modify our storage by accident.
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
// ofNullable turns "maybe null" into "definitely an Optional".
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}

