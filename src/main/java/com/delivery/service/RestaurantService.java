package com.delivery.service;

import com.delivery.models.Restaurant;
import com.delivery.repository.RestaurantRepository;
import java.util.List;

public class RestaurantService {
    private RestaurantRepository restaurantRepository = new RestaurantRepository();

    public void addRestaurant(Restaurant restaurant) {
        restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
}