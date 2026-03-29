package com.health_app.service;

import com.health_app.model.*;
import com.health_app.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HealthAnalyzerService {

    @Autowired
    private ProductRepository repo;

    public HealthReport analyzeProduct(int id) {

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int totalScore = product.getIngredients()
                .stream()
                .mapToInt(Ingredient::getHealthScore)
                .sum();

        String category;

        if (totalScore > 80) category = "Healthy";
        else if (totalScore > 50) category = "Moderate";
        else category = "Unhealthy";

        return new HealthReport(product.getName(), totalScore, category);
    }
}