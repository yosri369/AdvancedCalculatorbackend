package com.calculator.scientific_calculator_api.model;

import java.util.List;

public class EquationResponse {
    private List<Double> solutions;
    private boolean success;
    private String error;
    private String explanation;

    public EquationResponse() {
    }

    public EquationResponse(List<Double> solutions, boolean success, String error, String explanation) {
        this.solutions = solutions;
        this.success = success;
        this.error = error;
        this.explanation = explanation;
    }

    public List<Double> getSolutions() {
        return solutions;
    }

    public void setSolutions(List<Double> solutions) {
        this.solutions = solutions;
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

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}
