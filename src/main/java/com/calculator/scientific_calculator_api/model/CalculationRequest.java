package com.calculator.scientific_calculator_api.model;

public class CalculationRequest {
    private String expression;
    private String language;

    public CalculationRequest() {
    }

    public CalculationRequest(String expression, String language) {
        this.expression = expression;
        this.language = language;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
