package com.calculator.scientific_calculator_api.service;

import com.calculator.scientific_calculator_api.model.MatrixRequest;
import com.calculator.scientific_calculator_api.model.MatrixResponse;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.LUDecomposition;
import org.apache.commons.math3.linear.RealMatrix;
import org.springframework.stereotype.Service;

@Service
public class MatrixService {
    public MatrixResponse performOperation(MatrixRequest request) {
        try {
            String operation = request.getOperation().toLowerCase();

            switch (operation) {
                case "add":
                    return addMatrices(request.getMatrixA(), request.getMatrixB());
                case "subtract":
                    return subtractMatrices(request.getMatrixA(), request.getMatrixB());
                case "multiply":
                    return multiplyMatrices(request.getMatrixA(), request.getMatrixB());
                case "determinant":
                    return calculateDeterminant(request.getMatrixA());
                case "inverse":
                    return inverseMatrix(request.getMatrixA());
                case "transpose":
                    return transposeMatrix(request.getMatrixA());
                default:
                    return new MatrixResponse(null, null, false, "Unknown operation: " + operation);
            }

        } catch (Exception e) {
            return new MatrixResponse(null, null, false, "Error: " + e.getMessage());
        }
    }

    private MatrixResponse addMatrices(double[][] a, double[][] b) {
        RealMatrix matrixA = new Array2DRowRealMatrix(a);
        RealMatrix matrixB = new Array2DRowRealMatrix(b);
        RealMatrix result = matrixA.add(matrixB);
        return new MatrixResponse(result.getData(), null, true, null);
    }

    private MatrixResponse subtractMatrices(double[][] a, double[][] b) {
        RealMatrix matrixA = new Array2DRowRealMatrix(a);
        RealMatrix matrixB = new Array2DRowRealMatrix(b);
        RealMatrix result = matrixA.subtract(matrixB);
        return new MatrixResponse(result.getData(), null, true, null);
    }

    private MatrixResponse multiplyMatrices(double[][] a, double[][] b) {
        RealMatrix matrixA = new Array2DRowRealMatrix(a);
        RealMatrix matrixB = new Array2DRowRealMatrix(b);
        RealMatrix result = matrixA.multiply(matrixB);
        return new MatrixResponse(result.getData(), null, true, null);
    }

    private MatrixResponse calculateDeterminant(double[][] a) {
        RealMatrix matrix = new Array2DRowRealMatrix(a);
        LUDecomposition luDecomposition = new LUDecomposition(matrix);
        double determinant = luDecomposition.getDeterminant();
        return new MatrixResponse(null, determinant, true, null);
    }

    private MatrixResponse inverseMatrix(double[][] a) {
        RealMatrix matrix = new Array2DRowRealMatrix(a);
        RealMatrix inverse = new LUDecomposition(matrix).getSolver().getInverse();
        return new MatrixResponse(inverse.getData(), null, true, null);
    }

    private MatrixResponse transposeMatrix(double[][] a) {
        RealMatrix matrix = new Array2DRowRealMatrix(a);
        RealMatrix transpose = matrix.transpose();
        return new MatrixResponse(transpose.getData(), null, true, null);
    }
}
