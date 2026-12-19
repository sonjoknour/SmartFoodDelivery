package com.delivery.patterns;

import com.delivery.enums.PaymentStatus;
import com.delivery.interfaces.PaymentStrategy;
import com.delivery.models.Order;

public class PaymentFactory {

    public PaymentStrategy createPayment(PaymentStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("PaymentStatus cannot be null");
        }
        final boolean allowPayment = (status == PaymentStatus.PENDING || status == PaymentStatus.PAID);
        final String methodName = status.name();

        return new PaymentStrategy() {
            @Override
            public boolean pay(Order order, double amount) {
                return allowPayment && amount > 0;
            }

            @Override
            public String getMethodName() {
                return methodName;
            }
        };
    }
}