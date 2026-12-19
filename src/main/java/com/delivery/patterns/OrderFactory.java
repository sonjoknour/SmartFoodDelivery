package com.delivery.patterns;

import com.delivery.enums.OrderStatus;
import com.delivery.enums.OrderType;
import com.delivery.models.Order;
import com.delivery.models.OrderItem;
import com.delivery.models.Restaurant;
import com.delivery.models.User;
import java.util.List;

public class OrderFactory {

    public Order createOrder(OrderType type, User customer, Restaurant restaurant, List<OrderItem> items) {
        if (type == null) {
            throw new IllegalArgumentException("OrderType cannot be null");
        }
        Order order = new Order();
        order.setOrderType(type);
        order.setCustomer(customer);
        if (restaurant != null) {
            order.setRestaurantId(restaurant.getId());
        }
        order.setOrderItems(items);
        order.setStatus(OrderStatus.PENDING);
        return order;
    }
}