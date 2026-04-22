package com.restaurant.ex3.repository;

import com.restaurant.common.model.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DishRepository {
    private List<Dish> dishList;

    public DishRepository() {
        dishList  = new ArrayList<>();
        dishList.add(new Dish(1, "food 1", 15000, "false"));
        dishList.add(new Dish(2, "food 2", 14000, "true"));
        dishList.add(new Dish(3, "food 3", 23000, "true"));
        dishList.add(new Dish(4, "food 4", 19000, "true"));
    }

    public List<Dish> getDishList() {
        return dishList;
    }

    public Dish getById(int id) {
        return dishList.stream().filter(d->d.id()==id).findFirst().orElse(null);
    }

    public void save(Dish updatedDish) {
        for (int i = 0; i < dishList.size(); i++) {
            if (dishList.get(i).id() == updatedDish.id()) {
                dishList.set(i, updatedDish);
                return;
            }
        }
    }
}
