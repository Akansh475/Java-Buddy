package com.health_app.model;

public class HealthReport {

    private String category;
    private int totalScore;
    private String reason;

    public HealthReport(String category, int totalScore, String reason) {
        this.category = category;
        this.totalScore = totalScore;
        this.reason = reason;
    }

    public String getCategory() { return category; }
    public int getTotalScore() { return totalScore; }
    public String getReason() { return reason; }
}