package com.example.SpringSecurity.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class HelloController {
    @GetMapping("/")
    public String method(HttpSession session){
        String sessionId = session.getId();
        return "Hello, World! Your session ID is: " + sessionId;
    }
}
