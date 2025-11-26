package com.example.level_up_gamer_backend.service;

import com.example.level_up_gamer_backend.model.Product;
import com.example.level_up_gamer_backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Product findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    
    public void reduceStock(Long productId, int quantity) {
        Product product = repository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + productId));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Stock insuficiente para el producto: " + product.getTitle());
        }

        product.setStock(product.getStock() - quantity);
        repository.save(product);
    }
}