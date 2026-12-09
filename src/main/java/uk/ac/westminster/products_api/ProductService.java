package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {
    // Declared as the INTERFACE. This class never names
    // InMemoryProductRepository, and never finds out which
    // implementation it was given.
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    // The service decides that "not found" is an exception;
    // Activity 3's handler decides that it means HTTP 404.
    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        findById(id); // throws 404 if it is not there
        repository.delete(id);
    }
}
