package com.delivery.repository;

import com.delivery.enums.OrderStatus;
import com.delivery.models.Order;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderRepository implements com.delivery.interfaces.OrderRepository {
    private final Map<Integer, Order> orders = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @Override
    public Order save(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (order.getId() <= 0) {
            order.setId(idGenerator.getAndIncrement());
        } else if (order.getId() >= idGenerator.get()) {
            idGenerator.set(order.getId() + 1);
        }
        orders.put(order.getId(), order);
        return order;
    }

    @Override
    public Optional<Order> findById(int id) {
        return Optional.ofNullable(orders.get(id));
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public List<Order> findByCustomerId(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getCustomer() != null && order.getCustomer().getId() == customerId) {
                result.add(order);
            }
        }
        return result;
    }

    @Override
    public List<Order> findByStatus(OrderStatus status) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getStatus() == status) {
                result.add(order);
            }
        }
        return result;
    }

    @Override
    public boolean deleteById(int id) {
        return orders.remove(id) != null;
    }
}