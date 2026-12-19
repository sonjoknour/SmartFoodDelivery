package com.delivery.interfaces;

import com.delivery.models.Order;

public interface DeliveryFeeStrategy {
    double calculateFee(Order order);
    String getStrategyName();
}