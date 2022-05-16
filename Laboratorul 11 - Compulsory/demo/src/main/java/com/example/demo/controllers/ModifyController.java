package com.example.demo.controllers;

import com.example.demo.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "/api/user")
@RestController
public class ModifyController {

    private List<User> userList = AddUserController.userList;

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(
            @PathVariable int id, @RequestParam String name) {
        User user = findById(id);
        if (user == null) {
            return new ResponseEntity<>(
                    "Product not found", HttpStatus.NOT_FOUND); //or GONE
        }
        user.setName(name);
        return new ResponseEntity<>(
                "Product updated successsfully", HttpStatus.OK);
    }

    public User findById(int id){
        for (User user : userList){
            if(user.getId() == id){
                return user;
            }
        }
        return null;
    }
}
