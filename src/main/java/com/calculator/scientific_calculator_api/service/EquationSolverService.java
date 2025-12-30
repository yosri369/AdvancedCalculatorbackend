package com.calculator.scientific_calculator_api.service;

import com.calculator.scientific_calculator_api.model.EquationRequest;
import com.calculator.scientific_calculator_api.model.EquationResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class EquationSolverService {
    public EquationResponse solveEquation(EquationRequest request) {
        try {
            String type = request.getType().toLowerCase();

            switch (type) {
                case "linear":
                    return solveLinear(request.getEquation());
                case "quadratic":
                    return solveQuadratic(request.getEquation());
                default:
                    return new EquationResponse(null, false, "Unsupported equation type", null);
            }

        } catch (Exception e) {
            return new EquationResponse(null, false, "Error solving equation: " + e.getMessage(), null);
        }
    }

    private EquationResponse solveLinear(String equation) {
        // Format: ax + b = c or ax = c
        try {
            String[] parts = equation.replace(" ", "").split("=");
            if (parts.length != 2) {
                return new EquationResponse(null, false, "Invalid equation format", null);
            }

            // Parse left side (ax + b)
            String left = parts[0];
            double c = Double.parseDouble(parts[1]);

            // Extract coefficient of x and constant
            Pattern pattern = Pattern.compile("([+-]?\\d*\\.?\\d*)x([+-]?\\d+\\.?\\d*)?");
            Matcher matcher = pattern.matcher(left);

            double a = 0;
            double b = 0;

            if (matcher.find()) {
                String aStr = matcher.group(1);
                if (aStr.equals("") || aStr.equals("+")) aStr = "1";
                if (aStr.equals("-")) aStr = "-1";
                a = Double.parseDouble(aStr);

                String bStr = matcher.group(2);
                if (bStr != null && !bStr.isEmpty()) {
                    b = Double.parseDouble(bStr);
                }
            }

            if (a == 0) {
                return new EquationResponse(null, false, "Not a valid linear equation (coefficient of x is 0)", null);
            }

            double solution = (c - b) / a;
            List<Double> solutions = new ArrayList<>();
            solutions.add(solution);

            String explanation = String.format("Linear equation: %.2fx + %.2f = %.2f\nSolution: x = %.4f", a, b, c, solution);

            return new EquationResponse(solutions, true, null, explanation);

        } catch (Exception e) {
            return new EquationResponse(null, false, "Error parsing linear equation: " + e.getMessage(), null);
        }
    }

    private EquationResponse solveQuadratic(String equation) {
        // Format: ax^2 + bx + c = 0
        try {
            equation = equation.replace(" ", "").replace("=0", "");

            // Extract coefficients
            double a = 0, b = 0, c = 0;

            // Pattern for ax^2
            Pattern patternA = Pattern.compile("([+-]?\\d*\\.?\\d*)x\\^2");
            Matcher matcherA = patternA.matcher(equation);
            if (matcherA.find()) {
                String aStr = matcherA.group(1);
                if (aStr.equals("") || aStr.equals("+")) aStr = "1";
                if (aStr.equals("-")) aStr = "-1";
                a = Double.parseDouble(aStr);
            }

            // Pattern for bx (but not x^2)
            Pattern patternB = Pattern.compile("([+-]?\\d*\\.?\\d*)x(?!\\^)");
            Matcher matcherB = patternB.matcher(equation);
            if (matcherB.find()) {
                String bStr = matcherB.group(1);
                if (bStr.equals("") || bStr.equals("+")) bStr = "1";
                if (bStr.equals("-")) bStr = "-1";
                b = Double.parseDouble(bStr);
            }

            // Pattern for constant c
            Pattern patternC = Pattern.compile("([+-]?\\d+\\.?\\d*)(?!x)$");
            Matcher matcherC = patternC.matcher(equation);
            if (matcherC.find()) {
                c = Double.parseDouble(matcherC.group(1));
            }

            if (a == 0) {
                return new EquationResponse(null, false, "Not a valid quadratic equation (coefficient of x^2 is 0)", null);
            }

            // Calculate discriminant
            double discriminant = b * b - 4 * a * c;
            List<Double> solutions = new ArrayList<>();
            String explanation;

            if (discriminant > 0) {
                double x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                double x2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                solutions.add(x1);
                solutions.add(x2);
                explanation = String.format("Quadratic equation: %.2fx² + %.2fx + %.2f = 0\nDiscriminant: %.4f\nTwo real solutions:\nx₁ = %.4f\nx₂ = %.4f",
                        a, b, c, discriminant, x1, x2);
            } else if (discriminant == 0) {
                double x = -b / (2 * a);
                solutions.add(x);
                explanation = String.format("Quadratic equation: %.2fx² + %.2fx + %.2f = 0\nDiscriminant: %.4f\nOne real solution (repeated root):\nx = %.4f",
                        a, b, c, discriminant, x);
            } else {
                double realPart = -b / (2 * a);
                double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);
                explanation = String.format("Quadratic equation: %.2fx² + %.2fx + %.2f = 0\nDiscriminant: %.4f\nTwo complex solutions:\nx₁ = %.4f + %.4fi\nx₂ = %.4f - %.4fi",
                        a, b, c, discriminant, realPart, imaginaryPart, realPart, imaginaryPart);
            }

            return new EquationResponse(solutions, true, null, explanation);

        } catch (Exception e) {
            return new EquationResponse(null, false, "Error parsing quadratic equation: " + e.getMessage(), null);
        }
    }
}
