package com.calculator.scientific_calculator_api.model;

public class MatrixResponse {
    private double[][] result;
    private Double scalarResult; // For determinant
    private boolean success;
    private String error;

    public MatrixResponse() {
    }

    public MatrixResponse(double[][] result, Double scalarResult, boolean success, String error) {
        this.result = result;
        this.scalarResult = scalarResult;
        this.success = success;
        this.error = error;
    }

    public double[][] getResult() {
        return result;
    }

    public void setResult(double[][] result) {
        this.result = result;
    }

    public Double getScalarResult() {
        return scalarResult;
    }

    public void setScalarResult(Double scalarResult) {
        this.scalarResult = scalarResult;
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
