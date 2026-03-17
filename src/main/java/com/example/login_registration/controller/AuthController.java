package com.example.login_registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.login_registration.dto.LoginRequest;
import com.example.login_registration.dto.RegisterRequest;
import com.example.login_registration.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

   @PostMapping("/register")
public String register(@RequestBody RegisterRequest request){
    return authService.register(request);
}
   @PostMapping("/login")
public String login(@RequestBody LoginRequest request){
    return authService.login(request);
}

}