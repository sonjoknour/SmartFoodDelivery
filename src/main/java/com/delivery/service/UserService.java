package com.delivery.service;

import com.delivery.models.User;
import com.delivery.repository.UserRepository;
import java.util.List;

public class UserService {
    private UserRepository userRepository = new UserRepository();

    public void registerUser(User user) {
        userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}