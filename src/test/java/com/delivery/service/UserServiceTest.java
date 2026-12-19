package com.delivery.service;

import com.delivery.models.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    @Test
    public void testRegisterAndGetAllUsers() {
        UserService userService = new UserService();
        User user = new User(1, "Saja", "saja@test.com");
        
        userService.registerUser(user);
        
        assertNotNull(userService.getAllUsers());
        assertEquals(1, userService.getAllUsers().size());
        assertEquals("Saja", userService.getAllUsers().get(0).getName());
    }
}