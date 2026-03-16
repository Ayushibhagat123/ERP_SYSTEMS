package com.example.erp.product;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(Product product) {
        return repo.save(product);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product update(Long id, Product p) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(p.getName());
        product.setPrice(p.getPrice());
        product.setStock(p.getStock());

        return repo.save(product);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
