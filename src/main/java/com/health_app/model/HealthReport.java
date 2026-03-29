package com.health_app.model;

public class HealthReport {

    private String productName;
    private int totalScore;
    private String category;

    // ✅ Constructor
    public HealthReport(String productName, int totalScore, String category) {
        this.productName = productName;
        this.totalScore = totalScore;
        this.category = category;
    }

    // ✅ Getters

    public String getProductName() {
        return productName;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public String getCategory() {
        return category;
    }

    // (Optional but good practice)
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}