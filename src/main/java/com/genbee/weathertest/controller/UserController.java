package com.genbee.weathertest.controller;

import com.genbee.weathertest.model.User;
import com.genbee.weathertest.model.UserBase;
import com.genbee.weathertest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public User createUser(@RequestBody UserBase user) {
        return userService.createUser(user);
    }

    @GetMapping("/{user_id}")
    public Object readUser(@PathVariable int user_id) {
        return userService.readUser(user_id);
    }

    @PutMapping("/{user_id}")
    public Object updateUser(@PathVariable int user_id, @RequestBody UserBase user) {
        return userService.updateUser(user_id, user);
    }

    @DeleteMapping("/{user_id}")
    public Object deleteUser(@PathVariable int user_id) {
        return userService.deleteUser(user_id);
    }
}