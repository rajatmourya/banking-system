package com.bankingsystem.user_service.controller;

import com.bankingsystem.user_service.security.JwtService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String,String> body) {
        String username = body.get("username");
        return jwtService.generateToken(username);
    }

}
