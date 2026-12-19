package com.delivery.repository;
import com.delivery.models.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private List<Order> orders = new ArrayList<>();

    //add new order
    public void save(Order order) {
        orders.add(order);
    }

    // return all orders
    public List<Order> findAll() {
        return orders;
    }
}