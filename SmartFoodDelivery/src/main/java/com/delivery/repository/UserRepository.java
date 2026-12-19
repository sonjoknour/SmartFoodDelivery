package com.delivery.repository;
import com.delivery.models.User;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    // add new user
    public void save(User user) {
        users.add(user);
    }

    // return all users
    public List<User> findAll() {
        return users;
    }
}