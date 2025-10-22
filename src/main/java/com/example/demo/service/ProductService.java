package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.repository.ProductRepository;
import com.example.demo.entity.Product;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }
}

