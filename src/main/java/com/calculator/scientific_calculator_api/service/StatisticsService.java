package com.calculator.scientific_calculator_api.service;

import com.calculator.scientific_calculator_api.model.StatisticsRequest;
import com.calculator.scientific_calculator_api.model.StatisticsResponse;
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsService {
    public StatisticsResponse calculateStatistics(StatisticsRequest request) {
        try {
            List<Double> data = request.getData();

            if (data == null || data.isEmpty()) {
                return new StatisticsResponse(0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, false, "No data provided");
            }

            // Use Apache Commons Math for statistics
            DescriptiveStatistics stats = new DescriptiveStatistics();
            for (Double value : data) {
                stats.addValue(value);
            }

            double mean = stats.getMean();
            double median = stats.getPercentile(50);
            Double mode = calculateMode(data);
            double standardDeviation = stats.getStandardDeviation();
            double variance = stats.getVariance();
            double min = stats.getMin();
            double max = stats.getMax();
            double range = max - min;
            double sum = stats.getSum();
            int count = (int) stats.getN();
            double q1 = stats.getPercentile(25);
            double q3 = stats.getPercentile(75);

            // Generate histogram data
            Map<String, List<Double>> histogram = generateHistogram(data, 10);

            return new StatisticsResponse(
                    mean, median, mode, standardDeviation, variance,
                    min, max, range, sum, count, q1, q3, histogram,
                    true, null
            );

        } catch (Exception e) {
            return new StatisticsResponse(
                    0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null,
                    false, "Error calculating statistics: " + e.getMessage()
            );
        }
    }

    private Double calculateMode(List<Double> data) {
        Map<Double, Long> frequencyMap = data.stream()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

        long maxFrequency = Collections.max(frequencyMap.values());

        // Only return mode if it appears more than once
        if (maxFrequency == 1) {
            return null;
        }

        List<Double> modes = frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue() == maxFrequency)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        // Return the first mode if there are multiple
        return modes.isEmpty() ? null : modes.get(0);
    }

    private Map<String, List<Double>> generateHistogram(List<Double> data, int bins) {
        Map<String, List<Double>> histogram = new HashMap<>();

        double min = Collections.min(data);
        double max = Collections.max(data);
        double binWidth = (max - min) / bins;

        List<String> labels = new ArrayList<>();
        List<Double> frequencies = new ArrayList<>();

        for (int i = 0; i < bins; i++) {
            double binStart = min + i * binWidth;
            double binEnd = min + (i + 1) * binWidth;

            final int currentBin = i;
            long count = data.stream()
                    .filter(value -> {
                        if (currentBin == bins - 1) {
                            return value >= binStart && value <= binEnd;
                        } else {
                            return value >= binStart && value < binEnd;
                        }
                    })
                    .count();

            labels.add(String.format("%.2f-%.2f", binStart, binEnd));
            frequencies.add((double) count);
        }

        histogram.put("labels", labels.stream().map(s -> Double.valueOf(s.hashCode())).collect(Collectors.toList()));
        histogram.put("frequencies", frequencies);

        return histogram;
    }
}
