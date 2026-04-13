package com.example.promotion_manager.repository;

import com.example.promotion_manager.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {
}