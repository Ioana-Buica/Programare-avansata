package com.example.demo.service;

import com.example.demo.controllers.AddUserController;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FriendshipsService {

    private List<User> userList = AddUserController.userList;

    // find the two users
    // add their friendship
    // if they are in database
    public void addRelationship(String name1, String name2){
        User user1 = userList.stream()
                    .filter(p -> p.getName().equals(name1))
                        .findFirst()
                        .orElse(null);

        User user2 = userList.stream()
                .filter(p -> p.getName().equals(name2))
                .findFirst()
                .orElse(null);

        if(user1 != null && user2 != null){
            user1.addFriend(user2);
            user2.addFriend(user1);
        }
    }

    // for each user we determine how many users have more friends
    // we add the user in top K most popular persons in the network
    // if they have less or equal than k 
    // more users with more friends
    public List<User> mostPopularity(int numberK){

        List<User> popular = new ArrayList<>();

        for(User user1: userList){
            int ranking = 0;
            for (User user2: userList){
                if(user1.numberFriends() < user2.numberFriends()){
                    ranking++;
                }
            }
            if(ranking < numberK){
                popular.add(user1);
            }
        }

        return popular;
    }
}
