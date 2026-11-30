package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public List<String> getAllSummaries() {
        return repository.findAll()
                .stream()
                .map(Product::getSummary)
                .toList();
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<Product> findByName(String name) {
        return repository.findAll()
                .stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public void deleteProduct(Long id) {
        getProductById(id);
        repository.delete(id);
    }
}