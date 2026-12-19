package com.delivery.repository;

import com.delivery.enums.DriverStatus;
import com.delivery.models.Driver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class DriverRepository {
    private final Map<Integer, Driver> drivers = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public Driver save(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        if (driver.getId() <= 0) {
            driver.setId(idGenerator.getAndIncrement());
        } else if (driver.getId() >= idGenerator.get()) {
            idGenerator.set(driver.getId() + 1);
        }
        drivers.put(driver.getId(), driver);
        return driver;
    }

    public Optional<Driver> findById(int id) {
        return Optional.ofNullable(drivers.get(id));
    }

    public List<Driver> findAll() {
        return new ArrayList<>(drivers.values());
    }

    public List<Driver> findByStatus(DriverStatus status) {
        List<Driver> result = new ArrayList<>();
        for (Driver driver : drivers.values()) {
            if (driver.getStatus() == status) {
                result.add(driver);
            }
        }
        return result;
    }

    public boolean deleteById(int id) {
        return drivers.remove(id) != null;
    }
}