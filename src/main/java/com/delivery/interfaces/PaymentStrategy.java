package com.delivery.interfaces;

import com.delivery.models.Order;

public interface PaymentStrategy {
    boolean pay(Order order, double amount);
    String getMethodName();
}