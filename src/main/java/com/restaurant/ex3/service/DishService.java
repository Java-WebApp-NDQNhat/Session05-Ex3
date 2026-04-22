package com.restaurant.ex3.service;

import com.restaurant.common.model.Dish;
import com.restaurant.ex3.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {
    private DishRepository dishRepository;

    @Autowired
    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    public List<Dish> getAll() {
        return dishRepository.getDishList();
    }

    public Dish getById(int id) {
        return dishRepository.getById(id);
    }

    public void save(Dish updt) {
        dishRepository.save(updt);
    }
}
