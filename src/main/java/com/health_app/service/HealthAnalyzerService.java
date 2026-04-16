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

        Product p = repo.findById(id).orElse(null);

        if(p == null) {
            return new HealthReport("Unknown", 0, "Product not found");
        }

        int score = p.getCalories();

        String category;
        String reason;

        if(score > 200){
            category = "Unhealthy";
            reason = "High calories";
        } else if(score > 100){
            category = "Moderate";
            reason = "Medium calories";
        } else {
            category = "Healthy";
            reason = "Low calories";
        }

        return new HealthReport(category, score, reason);
    }
}