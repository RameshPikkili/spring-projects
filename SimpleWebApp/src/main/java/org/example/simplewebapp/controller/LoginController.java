package org.example.simplewebapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @RequestMapping("/login")
    public String login(){
        return "login in progress..";
    }

    @RequestMapping("/home2")
    public String greet(){
        return "login in progress  home upi..";
    }


}
