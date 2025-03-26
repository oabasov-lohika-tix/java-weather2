package com.genbee.weathertest.service;

import com.genbee.weathertest.model.User;
import com.genbee.weathertest.model.UserBase;
import com.genbee.weathertest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(UserBase user) {
        // Business logic to create a user
        return userRepository.save(new User(user));
    }

    public Object readUser(int user_id) {
        // Business logic to read a user
        return userRepository.findById(user_id).orElseThrow();
    }

    public Object updateUser(int user_id, UserBase user) {
        // Business logic to update a user
        return userRepository.findById(user_id)
                .map(existingUser -> {
                    // Update user attributes
                    return userRepository.save(existingUser);
                })
                .orElseThrow();
    }

    public Object deleteUser(int user_id) {
        // Business logic to delete a user
        return userRepository.findById(user_id)
                .map(user -> {
                    userRepository.delete(user);
                    return "User deleted successfully";
                })
                .orElse("User not found");
    }
}