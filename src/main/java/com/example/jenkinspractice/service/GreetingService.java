package com.example.jenkinspractice.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String greet(String name) {
        String recipient = name == null || name.isBlank() ? "World" : name.strip();
        return "Hello, " + recipient + "!";
    }
}
