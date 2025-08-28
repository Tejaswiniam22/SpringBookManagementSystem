
package com.example.springapi.controller;

import com.example.springapi.model.User;
import com.example.springapi.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping("/me")
    public Object me() {
        // returns list of usernames (for demo) - protected endpoint
        return userService.findAll().stream().map(User::getUsername).collect(Collectors.toList());
    }
}
