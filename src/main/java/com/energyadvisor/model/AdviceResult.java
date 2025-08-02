package com.energyadvisor.model;

import java.util.List;

public class AdviceResult {
    private double predictedSavings;
    private List<String> suggestions;

    public double getPredictedSavings() { return predictedSavings; }
    public void setPredictedSavings(double predictedSavings) { this.predictedSavings = predictedSavings; }

    public List<String> getSuggestions() { return suggestions; }
    public void setSuggestions(List<String> suggestions) { this.suggestions = suggestions; }
}
