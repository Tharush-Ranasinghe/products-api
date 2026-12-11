package uk.ac.westminster.products_api;

import uk.ac.westminster.products_api.Repository.ProductRepository;
import uk.ac.westminster.products_api.Exception.ProductNotFoundException;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }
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

    public List<Product> findByName(String name){
        return repository.findAll().stream().filter(p -> p.getName().contains(name)).toList();
    }

public List<String> getALlSummaries(){

        return repository.findAll().stream().map(Product::getSummary).toList();
}

}
