package com.example.nisum.service;


import com.example.nisum.entity.Product;
import com.example.nisum.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Create
    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    // Read All
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Read By Id
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Update
    public Product updateProduct(Long id, Product product) {

        Product existing = getProductById(id);

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());

        return repository.save(existing);
    }

    // Delete
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}