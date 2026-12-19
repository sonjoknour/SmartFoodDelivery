package com.delivery.service;

import com.delivery.models.Order;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

	@Test
    public void testCreateAndGetOrders() {
        OrderService orderService = new OrderService();
        Order order = new Order();
        order.setId(1);
        order.setTotalPrice(50.0);
        
        orderService.createOrder(order);
        
        assertNotNull(orderService.getAllOrders());
        assertEquals(1, orderService.getAllOrders().size());
    }
}