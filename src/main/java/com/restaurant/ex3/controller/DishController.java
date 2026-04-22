package com.restaurant.ex3.controller;

import com.restaurant.common.model.Dish;
import com.restaurant.ex3.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/bai3")
public class DishController {
    private DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/dishes")
    public String getDishes(Model model) {
        List<Dish> list = dishService.getAll();
        if (list.isEmpty()) {
            model.addAttribute("errorMessage", "Danh sách trống!");
            return "dish-list";
        }

        model.addAttribute("dishes", dishService.getAll());
        return "dish-list";
    }

    @GetMapping("/edit/{id}")
    public String getDetail(Model model, @PathVariable("id") String id) {
        Dish item = dishService.getById(Integer.parseInt(id));
        if (item == null) {
            model.addAttribute("errorMess", "Không tồn tại!");
            return "edit-detail";
        }

        model.addAttribute("dish", item);
        return "edit-detail";
    }

    @PostMapping("/edit/save")
    public String saveData(@ModelAttribute("dish") Dish dish) {
        dishService.save(dish);
        return "redirect:/bai3/dishes";
    }
}
