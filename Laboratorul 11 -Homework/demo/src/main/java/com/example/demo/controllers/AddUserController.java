package com.example.demo.controllers;

import com.example.demo.lab10.commands.Register;
import com.example.demo.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.repository.UserRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RequestMapping(path = "/api/user")
@RestController
public class AddUserController {

    public static List<User> userList = new ArrayList<>();

    @PostMapping
    public int addUser(@RequestBody String name){

        int id = 1 + userList.size();
        //user.setId((long) id);
        userList.add(new User((long) id, name,null));

        // add user in database
        try {
            Register.create(name);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return id;
    }

    @PostMapping(value = "/obj", consumes="application/json")
    public ResponseEntity<String> createProduct(@RequestBody User user) {
        userList.add(user);
        return new ResponseEntity<>(
                "User created successfully", HttpStatus.CREATED);
    }
}
