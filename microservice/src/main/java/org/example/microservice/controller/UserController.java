package org.example.microservice.controller;

import org.example.microservice.services.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService  userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

}
