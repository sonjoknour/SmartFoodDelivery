package com.delivery.interfaces;

import com.delivery.enums.OrderStatus;
import com.delivery.models.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(int id);
    List<Order> findAll();
    List<Order> findByCustomerId(int customerId);
    List<Order> findByStatus(OrderStatus status);
    boolean deleteById(int id);
}