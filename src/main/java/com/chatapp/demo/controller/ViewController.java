package com.chatapp.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/rooms")
    public String roomsPage() {
        return "rooms";
    }

    @GetMapping("/chat")
    public String chatPage() {
        return "chat";
    }
}
