package com.india.securityAndDocker.controller;


import com.india.securityAndDocker.model.Users;
import com.india.securityAndDocker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public Users getRegistered(@RequestBody Users user) {
        return service.register(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody Users user) {

        return service.verify(user) ;
    }
}
