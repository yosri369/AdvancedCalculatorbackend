package com.calculator.scientific_calculator_api.model;

import java.util.List;
import java.util.Map;

public class StatisticsResponse {
    private double mean;
    private double median;
    private Double mode;
    private double standardDeviation;
    private double variance;
    private double min;
    private double max;
    private double range;
    private double sum;
    private int count;
    private double q1; // First quartile
    private double q3; // Third quartile
    private Map<String, List<Double>> histogram;
    private boolean success;
    private String error;

    public StatisticsResponse() {
    }

    public StatisticsResponse(double mean, double median, Double mode, double standardDeviation,
                              double variance, double min, double max, double range, double sum,
                              int count, double q1, double q3, Map<String, List<Double>> histogram,
                              boolean success, String error) {
        this.mean = mean;
        this.median = median;
        this.mode = mode;
        this.standardDeviation = standardDeviation;
        this.variance = variance;
        this.min = min;
        this.max = max;
        this.range = range;
        this.sum = sum;
        this.count = count;
        this.q1 = q1;
        this.q3 = q3;
        this.histogram = histogram;
        this.success = success;
        this.error = error;
    }

    // Getters and Setters
    public double getMean() {
        return mean;
    }

    public void setMean(double mean) {
        this.mean = mean;
    }

    public double getMedian() {
        return median;
    }

    public void setMedian(double median) {
        this.median = median;
    }

    public Double getMode() {
        return mode;
    }

    public void setMode(Double mode) {
        this.mode = mode;
    }

    public double getStandardDeviation() {
        return standardDeviation;
    }

    public void setStandardDeviation(double standardDeviation) {
        this.standardDeviation = standardDeviation;
    }

    public double getVariance() {
        return variance;
    }

    public void setVariance(double variance) {
        this.variance = variance;
    }

    public double getMin() {
        return min;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public double getMax() {
        return max;
    }

    public void setMax(double max) {
        this.max = max;
    }

    public double getRange() {
        return range;
    }

    public void setRange(double range) {
        this.range = range;
    }

    public double getSum() {
        return sum;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public double getQ1() {
        return q1;
    }

    public void setQ1(double q1) {
        this.q1 = q1;
    }

    public double getQ3() {
        return q3;
    }

    public void setQ3(double q3) {
        this.q3 = q3;
    }

    public Map<String, List<Double>> getHistogram() {
        return histogram;
    }

    public void setHistogram(Map<String, List<Double>> histogram) {
        this.histogram = histogram;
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
