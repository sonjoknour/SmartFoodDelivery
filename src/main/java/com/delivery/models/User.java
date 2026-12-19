package com.delivery.models;

import com.delivery.enums.UserRole;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
    private UserRole role;

    // Default Constructor
    public User() {
    }

    // Parameterized Constructor (kept for Phase 1 compatibility)
    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = UserRole.CUSTOMER;
    }

    // Extended Constructor for Phase 2
    public User(int id, String name, String email, String password, UserRole role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role != null ? role : UserRole.CUSTOMER;
    }

    // Getters and Setters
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}