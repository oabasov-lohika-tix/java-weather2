package com.genbee.weathertest.model;

public class User extends UserBase {

    private int id;

    public User(UserBase user) {
        super();

        this.setName(user.getName());
        this.setEmail(user.getEmail());
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}