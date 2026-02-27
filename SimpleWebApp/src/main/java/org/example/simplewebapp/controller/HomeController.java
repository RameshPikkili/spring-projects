package org.example.simplewebapp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return "wellcome to my my village";
    }

    @RequestMapping("/home")
    public String about(){
        return "this is my new home..";
    }

}
