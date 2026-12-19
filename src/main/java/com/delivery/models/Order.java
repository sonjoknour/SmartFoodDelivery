package com.delivery.models;

import com.delivery.enums.OrderStatus;
import com.delivery.enums.OrderType;
import com.delivery.enums.PaymentStatus;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private User customer;
    private int restaurantId;
    private Integer driverId;
    private List<FoodItem> items;
    private List<OrderItem> orderItems;
    private double totalPrice;
    private double deliveryFee;
    private String deliveryAddress;
    private OrderStatus status;
    private OrderType orderType;
    private PaymentStatus paymentStatus;

    // Default Constructor
    public Order() {
        this.items = new ArrayList<>();
        this.orderItems = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.orderType = OrderType.STANDARD;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    // Parameterized Constructor (kept for Phase 1 compatibility)
    public Order(int id, User customer, List<FoodItem> items, double totalPrice) {
        this();
        this.id = id;
        this.customer = customer;
        this.items = items != null ? items : new ArrayList<>();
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

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public Integer getDriverId() {
        return driverId;
    }

    public void setDriverId(Integer driverId) {
        this.driverId = driverId;
    }

    public List<FoodItem> getItems() {
        return items;
    }

    public void setItems(List<FoodItem> items) {
        this.items = items != null ? items : new ArrayList<>();
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems != null ? orderItems : new ArrayList<>();
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}