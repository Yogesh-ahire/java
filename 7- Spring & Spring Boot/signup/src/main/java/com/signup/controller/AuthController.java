package com.signup.controller;

import com.signup.model.User;
import com.signup.service.JwtService;
import com.signup.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Autowired
    UserService userService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;
    @PostMapping("/signup")
    public User add(@RequestBody User user) {
        return userService.add(user);
    }
    @GetMapping("/about")
    public String about() {
        return "welcome";
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        Authentication authentication =  authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getName(), user.getPassword()
                )
        );

        if(authentication.isAuthenticated()){
            return jwtService.generateToken(user.getName());
        }

        return "fail";
    }
}
