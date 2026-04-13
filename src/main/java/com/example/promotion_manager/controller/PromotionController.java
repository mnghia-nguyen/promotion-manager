package com.example.promotion_manager.controller;

import com.example.promotion_manager.model.Promotion;
import com.example.promotion_manager.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/promotions")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @GetMapping
    public String showList(Model model) {
        model.addAttribute("promotions", promotionService.findAll());
        model.addAttribute("promotion", new Promotion());
        return "promotion/list";
    }

    @PostMapping("/save")
    public String savePromotion(@Valid @ModelAttribute("promotion") Promotion promotion,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("promotions", promotionService.findAll());
            return "promotion/list";
        }

        promotionService.save(promotion);
        return "redirect:/promotions";
    }

    @GetMapping("/delete/{id}")
    public String deletePromotion(@PathVariable Long id) {
        promotionService.delete(id);
        return "redirect:/promotions";
    }
}