package com.delivery.repository;

import com.delivery.models.Restaurant;
import java.util.ArrayList;
import java.util.List;

public class RestaurantRepository {
    private List<Restaurant> restaurants = new ArrayList<>();

    // add new restaurant
    public void save(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    // return all restaurants
    public List<Restaurant> findAll() {
        return restaurants;
    }
}