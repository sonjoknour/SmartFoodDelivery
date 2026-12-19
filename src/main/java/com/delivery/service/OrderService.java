package com.delivery.service;

import com.delivery.enums.OrderStatus;
import java.util.Optional;
import com.delivery.enums.OrderType;
import com.delivery.models.Order;
import com.delivery.models.OrderItem;
import com.delivery.models.Restaurant;
import com.delivery.models.User;
import com.delivery.patterns.OrderFactory;
import com.delivery.repository.OrderRepository;
import java.util.List;

public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderFactory orderFactory;

    public OrderService() {
        this.orderRepository = new OrderRepository();
        this.orderFactory = new OrderFactory();
    }

    public OrderService(OrderRepository orderRepository, OrderFactory orderFactory) {
        this.orderRepository = orderRepository != null ? orderRepository : new OrderRepository();
        this.orderFactory = orderFactory != null ? orderFactory : new OrderFactory();
    }

    // Phase 1 compatibility
    public void createOrder(Order order) {
        orderRepository.save(order);
    }

    public Order createOrder(OrderType type, User customer, Restaurant restaurant, List<OrderItem> items) {
        Order order = orderFactory.createOrder(type, customer, restaurant, items);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void updateStatus(int orderId, OrderStatus status) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isPresent()) {
            Order order = optionalOrder.get();
            order.setStatus(status);
            orderRepository.save(order);
        }
    }
}