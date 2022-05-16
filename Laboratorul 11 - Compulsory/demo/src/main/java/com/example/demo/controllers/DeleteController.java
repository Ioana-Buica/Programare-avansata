package com.example.demo.controllers;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping(path = "/api/user")
@RestController
public class DeleteController {

    private List<User> userList = AddUserController.userList;

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        User user = findById(id);
        if (user == null) {
            return new ResponseEntity<>(
                    "Product not found", HttpStatus.GONE);
        }
        userList.remove(user);
        return new ResponseEntity<>("Product removed", HttpStatus.OK);
    }

    public User findById(int id){
        for (User user : userList){
            if(user.getId() == id){
                return user;
            }
        }
        return null;
    }

    @DeleteMapping()
    public ResponseEntity<String> deleteUser(@RequestBody User user){

        Integer existUser = null;
        try {
            existUser = UserRepository.searchUser(user.getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (existUser == null) {
            return new ResponseEntity<>(
                    "User not found", HttpStatus.GONE);
        }
        try {
            UserRepository.deleteUser(user.getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("User removed", HttpStatus.OK);
    }

}
