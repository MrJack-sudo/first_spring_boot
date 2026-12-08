package com.example.com3as1.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.com3as1.entities.User;
import com.example.com3as1.repository.UserRepostitory;

@Service
public class UserService {
    private final UserRepostitory userRepostitory;

    public UserService(UserRepostitory userRepostitory) {
        this.userRepostitory = userRepostitory;
    }

    public List<User> getAllUsers() {
        return userRepostitory.findAll();
    }

    public void createUser(User user) {
        userRepostitory.save(user);
    }

}
