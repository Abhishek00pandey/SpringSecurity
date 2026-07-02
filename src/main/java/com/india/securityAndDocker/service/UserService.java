package com.india.securityAndDocker.service;

import com.india.securityAndDocker.model.Users;
import com.india.securityAndDocker.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;
    @Autowired
    private JWTservice jwtservice;
    @Autowired
    private AuthenticationManager authenticationManager;


    public BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public Users register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);

    }

    public String verify(Users user) {
        Authentication authentication=
                authenticationManager
                        .authenticate(new UsernamePasswordAuthenticationToken
                                (user.getUsername(), user.getPassword()));

       if(authentication.isAuthenticated())
           return jwtservice.generateToken(user.getUsername());

       return "fail";
    }
}
