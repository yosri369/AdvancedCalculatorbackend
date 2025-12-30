package com.calculator.scientific_calculator_api.controller;

import com.calculator.scientific_calculator_api.model.*;
import com.calculator.scientific_calculator_api.service.CalculatorService;
import com.calculator.scientific_calculator_api.service.EquationSolverService;
import com.calculator.scientific_calculator_api.service.MatrixService;
import com.calculator.scientific_calculator_api.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "http://localhost:3000")
public class CalculatorController {
    @Autowired
    private CalculatorService calculatorService;

    @Autowired
    private MatrixService matrixService;

    @Autowired
    private EquationSolverService equationSolverService;

    @Autowired
    private StatisticsService statisticsService;

    @PostMapping("/calculate")
    public ResponseEntity<CalculationResponse> calculate(@RequestBody CalculationRequest request) {
        CalculationResponse response = calculatorService.calculate(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/plot")
    public ResponseEntity<Map<String, Object>> plotFunction(
            @RequestParam String function,
            @RequestParam(defaultValue = "-10") double xMin,
            @RequestParam(defaultValue = "10") double xMax,
            @RequestParam(defaultValue = "100") int points
    ) {
        Map<String, Object> result = calculatorService.plotFunction(function, xMin, xMax, points);
        return ResponseEntity.ok(result);
    }


    @PostMapping("/matrix")
    public ResponseEntity<MatrixResponse> matrixOperation(@RequestBody MatrixRequest request) {
        MatrixResponse response = matrixService.performOperation(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/solve")
    public ResponseEntity<EquationResponse> solveEquation(@RequestBody EquationRequest request) {
        EquationResponse response = equationSolverService.solveEquation(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/statistics")
    public ResponseEntity<StatisticsResponse> calculateStatistics(@RequestBody StatisticsRequest request) {
        StatisticsResponse response = statisticsService.calculateStatistics(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Calculator API is running!");
    }
}
