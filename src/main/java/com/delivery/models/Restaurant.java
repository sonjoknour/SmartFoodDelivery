package com.delivery.models;

public class Restaurant {
    private int id;
    private String name;
    private String cuisineType;
    private boolean open;
    private double minimumOrderValue;
    private double deliveryZoneRadiusKm;

    public Restaurant() {
        this.open = true;
    }

    // Kept for Phase 1 compatibility
    public Restaurant(int id, String name, String cuisineType) {
        this.id = id;
        this.name = name;
        this.cuisineType = cuisineType;
        this.open = true;
        this.minimumOrderValue = 0.0;
        this.deliveryZoneRadiusKm = 10.0;
    }

    public Restaurant(int id, String name, String cuisineType, boolean open,
                      double minimumOrderValue, double deliveryZoneRadiusKm) {
        this.id = id;
        this.name = name;
        this.cuisineType = cuisineType;
        this.open = open;
        this.minimumOrderValue = minimumOrderValue;
        this.deliveryZoneRadiusKm = deliveryZoneRadiusKm;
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

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public double getMinimumOrderValue() {
        return minimumOrderValue;
    }

    public void setMinimumOrderValue(double minimumOrderValue) {
        this.minimumOrderValue = minimumOrderValue;
    }

    public double getDeliveryZoneRadiusKm() {
        return deliveryZoneRadiusKm;
    }

    public void setDeliveryZoneRadiusKm(double deliveryZoneRadiusKm) {
        this.deliveryZoneRadiusKm = deliveryZoneRadiusKm;
    }
}