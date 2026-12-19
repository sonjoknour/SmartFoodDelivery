package com.delivery.repository;
import com.delivery.models.FoodItem;
import java.util.ArrayList;
import java.util.List;

public class FoodItemRepository {
    private List<FoodItem> foodItems = new ArrayList<>();

    //  add new item
    public void save(FoodItem item) {
        foodItems.add(item);
    }

    //  return all items
    public List<FoodItem> findAll() {
        return foodItems;
    }
}