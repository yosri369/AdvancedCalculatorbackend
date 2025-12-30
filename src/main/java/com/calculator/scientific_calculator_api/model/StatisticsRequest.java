package com.calculator.scientific_calculator_api.model;

import java.util.List;

public class StatisticsRequest {
    private List<Double> data;

    public StatisticsRequest() {
    }

    public StatisticsRequest(List<Double> data) {
        this.data = data;
    }

    public List<Double> getData() {
        return data;
    }

    public void setData(List<Double> data) {
        this.data = data;
    }
}
