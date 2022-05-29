package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {

    private Long id;

    private String name;

    private List<User> friends = new ArrayList<>();

    public void addFriend(User friend){
        if(friends == null) {
            friends = new ArrayList<>();
            this.friends.add(friend);
        }
        else {
            this.friends.add(friend);
        }
    }

    // get just the names of the friends
    public List<String> getFriends() {
        List<String> friendsName = new ArrayList<>();
        if (friends != null){
            for (User friend : friends) {
                friendsName.add(friend.getName());
            }
            return friendsName;
        }
        else return null;
    }

    public int numberFriends(){
        if(friends != null) {
            return friends.size();
        }
        else return 0;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", friends=" + friends.size() +
                '}';
    }
}
