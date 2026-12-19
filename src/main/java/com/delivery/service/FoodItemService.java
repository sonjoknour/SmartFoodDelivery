package com.delivery.service;

import com.delivery.models.FoodItem;
import com.delivery.repository.FoodItemRepository;
import java.util.List;

public class FoodItemService {
    private FoodItemRepository foodItemRepository = new FoodItemRepository();

    public void addFoodItem(FoodItem item) {
        foodItemRepository.save(item);
    }

    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }
}