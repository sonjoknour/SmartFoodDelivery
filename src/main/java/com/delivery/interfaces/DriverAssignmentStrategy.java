package com.delivery.interfaces;

import com.delivery.models.Driver;
import com.delivery.models.Order;
import java.util.List;
import java.util.Optional;

public interface DriverAssignmentStrategy {
    Optional<Driver> assignDriver(Order order, List<Driver> availableDrivers);
    String getStrategyName();
}