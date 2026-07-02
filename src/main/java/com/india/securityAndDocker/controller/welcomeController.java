package com.india.securityAndDocker.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {

    @GetMapping("/")
    public String  greetings(HttpServletRequest request){
        return "Hello from Abhishek " + request.getSession().getId();
    }

}
