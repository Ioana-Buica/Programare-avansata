package com.example.demo.model;

public class UserRequest {
    private final String name;

    public UserRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "UserRequest{" +
                "name='" + name + '\'' +
                '}';
    }
}
