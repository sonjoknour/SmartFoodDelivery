package com.delivery.interfaces;

import com.delivery.enums.OrderStatus;
import com.delivery.models.Order;

public interface OrderObserver {
    void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}