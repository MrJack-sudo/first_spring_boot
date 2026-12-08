package com.example.com3as1.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.com3as1.entities.User;
import com.example.com3as1.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
