package com.calculator.scientific_calculator_api.model;

public class MatrixRequest {
    private double[][] matrixA;
    private double[][] matrixB;
    private String operation; // "add", "subtract", "multiply", "determinant", "inverse", "transpose"

    public MatrixRequest() {
    }

    public MatrixRequest(double[][] matrixA, double[][] matrixB, String operation) {
        this.matrixA = matrixA;
        this.matrixB = matrixB;
        this.operation = operation;
    }

    public double[][] getMatrixA() {
        return matrixA;
    }

    public void setMatrixA(double[][] matrixA) {
        this.matrixA = matrixA;
    }

    public double[][] getMatrixB() {
        return matrixB;
    }

    public void setMatrixB(double[][] matrixB) {
        this.matrixB = matrixB;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }
}
