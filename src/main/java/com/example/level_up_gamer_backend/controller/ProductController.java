package com.example.level_up_gamer_backend.controller;

import com.example.level_up_gamer_backend.model.Product;
import com.example.level_up_gamer_backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products") 
@CrossOrigin(origins = "http://localhost:5173") 
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public List<Product> listar() {
        return service.getAllProducts();
    }
    
    
    @PostMapping
    public Product crear(@RequestBody Product product) {
        return service.save(product); 
    }
}