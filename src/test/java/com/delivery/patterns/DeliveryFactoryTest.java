package com.delivery.patterns;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryFactoryTest {

    @Test
    public void testExpressDeliveryFee() {
        double fee = DeliveryFactory.calculateDeliveryFee("EXPRESS");
        assertEquals(15.0, fee);
    }

    @Test
    public void testStandardDeliveryFee() {
        double fee = DeliveryFactory.calculateDeliveryFee("STANDARD");
        assertEquals(5.0, fee);
    }
    
    @Test
    public void testNullDeliveryFee() {
        double fee = DeliveryFactory.calculateDeliveryFee(null);
        assertEquals(0.0, fee);
    }
}