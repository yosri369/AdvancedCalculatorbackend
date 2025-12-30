package com.calculator.scientific_calculator_api.repository;

import com.calculator.scientific_calculator_api.entity.CalculationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CalculationHistoryRepository extends JpaRepository<CalculationHistory, Long> {
    List<CalculationHistory> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<CalculationHistory> findTop10ByUserIdOrderByCreatedAtDesc(Long userId);
}
