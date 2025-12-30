package com.calculator.scientific_calculator_api.service;

import com.calculator.scientific_calculator_api.model.CalculationRequest;
import com.calculator.scientific_calculator_api.model.CalculationResponse;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CalculatorService {

    public CalculationResponse calculate(CalculationRequest request) {
        try {
            String expression = request.getExpression();

            // Clean and prepare the expression
            expression = preprocessExpression(expression);

            // Build and evaluate the expression
            Expression e = new ExpressionBuilder(expression).build();
            double result = e.evaluate();

            return new CalculationResponse(
                    request.getExpression(),
                    result,
                    true,
                    null
            );

        } catch (Exception e) {
            return new CalculationResponse(
                    request.getExpression(),
                    0,
                    false,
                    "Error evaluating expression: " + e.getMessage()
            );
        }
    }

    private String preprocessExpression(String expression) {
        // Remove spaces
        expression = expression.replaceAll("\\s+", "");

        // Replace common symbols
        expression = expression.replace("×", "*");
        expression = expression.replace("÷", "/");
        expression = expression.replace("π", String.valueOf(Math.PI));
        expression = expression.replace("e", String.valueOf(Math.E));

        return expression;
    }

    public Map<String, Object> plotFunction(String function, double xMin, double xMax, int points) {
        Map<String, Object> result = new HashMap<>();
        List<Double> xValues = new ArrayList<>();
        List<Double> yValues = new ArrayList<>();

        try {
            double step = (xMax - xMin) / points;

            for (int i = 0; i <= points; i++) {
                double x = xMin + (i * step);

                Expression e = new ExpressionBuilder(function)
                        .variable("x")
                        .build()
                        .setVariable("x", x);

                double y = e.evaluate();

                xValues.add(x);
                yValues.add(y);
            }

            result.put("xValues", xValues);
            result.put("yValues", yValues);
            result.put("success", true);
            result.put("error", null);

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", "Error plotting function: " + e.getMessage());
        }

        return result;
    }
}