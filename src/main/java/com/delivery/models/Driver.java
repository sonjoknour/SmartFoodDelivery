package com.delivery.models;

import com.delivery.enums.DriverStatus;
import com.delivery.enums.DriverType;

public class Driver {
    private int id;
    private String name;
    private String phone;
    private DriverType type;
    private DriverStatus status;
    private String currentZone;
    private int activeOrdersCount;

    public Driver() {
        this.type = DriverType.MOTORCYCLE;
        this.status = DriverStatus.AVAILABLE;
        this.activeOrdersCount = 0;
    }

    public Driver(int id, String name, String phone, DriverType type, String currentZone) {
        this();
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.type = type != null ? type : DriverType.MOTORCYCLE;
        this.currentZone = currentZone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public DriverType getType() {
        return type;
    }

    public void setType(DriverType type) {
        this.type = type;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public void setStatus(DriverStatus status) {
        this.status = status;
    }

    public String getCurrentZone() {
        return currentZone;
    }

    public void setCurrentZone(String currentZone) {
        this.currentZone = currentZone;
    }

    public int getActiveOrdersCount() {
        return activeOrdersCount;
    }

    public void setActiveOrdersCount(int activeOrdersCount) {
        this.activeOrdersCount = activeOrdersCount;
    }
}