package com.calculator.scientific_calculator_api.model;

public class CalculationResponse {
    private String expression;
    private double result;
    private boolean success;
    private String error;

    public CalculationResponse() {
    }

    public CalculationResponse(String expression, double result, boolean success, String error) {
        this.expression = expression;
        this.result = result;
        this.success = success;
        this.error = error;
    }

    // Getters and Setters
    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
