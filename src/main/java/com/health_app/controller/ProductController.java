package com.health_app.controller;

import com.health_app.model.*;
import com.health_app.repository.ProductRepository;
import com.health_app.service.HealthAnalyzerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @Autowired
    private HealthAnalyzerService service;

    // Create product
    @PostMapping
    public Product create(@RequestBody Product product) {
        return repo.save(product);
    }

    // Get all
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // Analyze
    @GetMapping("/{id}/analyze")
    public HealthReport analyze(@PathVariable int id) {
        return service.analyzeProduct(id);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted";
    }
}