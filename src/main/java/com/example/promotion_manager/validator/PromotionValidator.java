package com.example.promotion_manager.validator;

import com.example.promotion_manager.model.Promotion;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class PromotionValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Promotion.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        // Tạm thời để trống
    }
}