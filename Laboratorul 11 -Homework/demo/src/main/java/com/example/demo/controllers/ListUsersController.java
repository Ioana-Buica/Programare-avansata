package com.example.demo.controllers;

import com.example.demo.lab10.commands.Register;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping(path = "/api/user")
@RestController
public class ListUsersController {

    private List<User> userList = AddUserController.userList;

    @GetMapping
    public List<User> listUser(){
        return userList;
    }

    @GetMapping("/count")
    public int countUser() {
        return userList.size();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable("id") int id) {
        return userList.stream()
                .filter(p -> p.getId() == id)
                    .findFirst()
                    .orElse(null);
    }

}
