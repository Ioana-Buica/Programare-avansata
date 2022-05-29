package com.example.demo.controllers;

import com.example.demo.model.User;
import com.example.demo.service.FriendshipsService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RequestMapping(path = "/api/user")
@RestController
public class FriendshipsControllers {

    private List<User> userList = AddUserController.userList;
    private List<String> friendships = new ArrayList<>();

    @Autowired
    private FriendshipsService friendshipsService;

    @PostMapping("/insert")
    public String insertRelationship(@RequestBody String info) {
        String[] arrOfStr = info.split(" ", 2);

        String name1 = arrOfStr[0];
        String name2 = arrOfStr[1];

        String friendship = name1 + " -> " + name2;
        friendships.add(friendship);

        friendshipsService.addRelationship(name1,name2);

        return friendship;
    }

    @GetMapping("/list_relationship")
    public List<String>  listRelationship(){
        return friendships;
    }

    @GetMapping("/list_k_popular")
    public List<User>  listPopularity(@RequestBody String info){
        int numberK = Integer.parseInt(info);
        List<User> topK = friendshipsService.mostPopularity(numberK);
        topK.sort(Comparator.comparingInt(User::numberFriends).reversed());

        return topK;
    }
}