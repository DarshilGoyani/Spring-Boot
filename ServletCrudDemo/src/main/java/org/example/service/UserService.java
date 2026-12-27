package org.example.service;

import java.util.HashMap;
import java.util.List;

public class UserService {
    private Map<Integer, User> userDB;

    public UserService(){
        userDB = new HashMap<>();
    }

    public User createdUser(User userReq){
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public List<User> getAllUsers(){
        return (List<User>) userDB.values();
    }

    public User getUserById(Integer id){
        return userDB.get(id, null);
    }
}
