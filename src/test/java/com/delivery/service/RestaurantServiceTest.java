package com.delivery.service;

import com.delivery.models.Restaurant;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RestaurantServiceTest {

    @Test
    public void testAddAndGetRestaurants() {
        RestaurantService restaurantService = new RestaurantService();
        Restaurant restaurant = new Restaurant(1, "Pizza Palace", "Italian");
        
        restaurantService.addRestaurant(restaurant);
        
        assertNotNull(restaurantService.getAllRestaurants());
        assertEquals(1, restaurantService.getAllRestaurants().size());
        assertEquals("Pizza Palace", restaurantService.getAllRestaurants().get(0).getName());
    }
}