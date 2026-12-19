package com.delivery.service;

import com.delivery.enums.DriverStatus;
import com.delivery.enums.OrderStatus;
import com.delivery.models.Driver;
import com.delivery.models.Order;
import com.delivery.repository.DriverRepository;
import com.delivery.repository.OrderRepository;
import java.util.List;
import java.util.Optional;

public class DeliveryService {

    private final OrderRepository orderRepository;
    private final DriverRepository driverRepository;

    public DeliveryService() {
        this.orderRepository = new OrderRepository();
        this.driverRepository = new DriverRepository();
    }

    public DeliveryService(OrderRepository orderRepository, DriverRepository driverRepository) {
        this.orderRepository = orderRepository != null ? orderRepository : new OrderRepository();
        this.driverRepository = driverRepository != null ? driverRepository : new DriverRepository();
    }

    public boolean assignDriver(int orderId, int driverId) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        Optional<Driver> driverOpt = driverRepository.findById(driverId);
        if (!orderOpt.isPresent() || !driverOpt.isPresent()) {
            return false;
        }
        Order order = orderOpt.get();
        Driver driver = driverOpt.get();
        order.setDriverId(driverId);
        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);
        driver.setStatus(DriverStatus.BUSY);
        orderRepository.save(order);
        driverRepository.save(driver);
        return true;
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
}