package com.delivery.models;
import java.util.List;

public class Order {
    private int id;
    private User customer;
    private List<FoodItem> items;
    private double totalPrice;

    // Default Constructor
    public Order() {
    }

    // Parameterized Constructor
    public Order(int id, User customer, List<FoodItem> items, double totalPrice) {
        this.id = id;
        this.customer = customer;
        this.items = items;
        this.totalPrice = totalPrice;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public List<FoodItem> getItems() {
        return items;
    }

    public void setItems(List<FoodItem> items) {
        this.items = items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}