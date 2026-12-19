package com.delivery.service;

import com.delivery.models.FoodItem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FoodItemServiceTest {

    @Test
    public void testAddAndGetFoodItems() {
        FoodItemService foodItemService = new FoodItemService();
        FoodItem item = new FoodItem(1, "Burger", 25.0);
        
        foodItemService.addFoodItem(item);
        
        assertNotNull(foodItemService.getAllFoodItems());
        assertEquals(1, foodItemService.getAllFoodItems().size());
        assertEquals("Burger", foodItemService.getAllFoodItems().get(0).getName());
    }
}