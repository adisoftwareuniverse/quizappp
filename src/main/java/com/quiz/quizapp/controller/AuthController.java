package com.quiz.quizapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.quiz.quizapp.model.User;
import com.quiz.quizapp.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;


    // REGISTER USER
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        return userService.register(user);

    }


    // LOGIN USER
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password) {

        return userService.login(email, password);

    }

}