package com.calculator.scientific_calculator_api.model;

public class EquationRequest {
    private String equation;
    private String type; // "linear", "quadratic", "cubic"

    public EquationRequest() {
    }

    public EquationRequest(String equation, String type) {
        this.equation = equation;
        this.type = type;
    }

    public String getEquation() {
        return equation;
    }

    public void setEquation(String equation) {
        this.equation = equation;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
