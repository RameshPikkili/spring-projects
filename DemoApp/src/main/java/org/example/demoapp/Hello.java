package org.example.demoapp;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @RequestMapping("/")
    public String greet(){
        return "Greet world";
    }
    @RequestMapping("/college")
    public String college(){
        return "My college is aits";
    }
}
