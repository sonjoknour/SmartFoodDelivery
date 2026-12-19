package com.delivery.service;
import com.delivery.models.Restaurant;
import com.delivery.repository.RestaurantRepository;
import java.util.List;

public class RestaurantService {
    private RestaurantRepository restaurantRepository = new RestaurantRepository();

    // add new Restaurant
    public void addRestaurant(Restaurant restaurant) {
        restaurantRepository.save(restaurant);
    }

    // return all Restaurants
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
}