package com.delivery.patterns;
public class DeliveryFactory {

    //  Select Delivery type
    public static double calculateDeliveryFee(String deliveryType) {
        if (deliveryType == null) {
            return 0.0;
        }
        if (deliveryType.equalsIgnoreCase("EXPRESS")) {
            return 15.0; // fast
        } else if (deliveryType.equalsIgnoreCase("STANDARD")) {
            return 5.0;  // normal
        }
        return 0.0;
    }
}