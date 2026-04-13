package com.example.promotion_manager.service;

import com.example.promotion_manager.model.Promotion;

import java.util.List;

public interface PromotionService {
    List<Promotion> findAll();

    void save(Promotion promotion);

    void delete(Long id);

    Promotion findById(Long id);
}