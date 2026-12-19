package com.delivery.service;
import com.delivery.models.Order;
import com.delivery.repository.OrderRepository;
import java.util.List;

public class OrderService {
    private OrderRepository orderRepository = new OrderRepository();

    //  add and save new Order
    public void createOrder(Order order) {
        orderRepository.save(order);
    }

    // return all Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}