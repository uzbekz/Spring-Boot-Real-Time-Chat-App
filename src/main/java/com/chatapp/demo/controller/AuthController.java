package com.chatapp.demo.controller;

import com.chatapp.demo.model.User;
import com.chatapp.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService service;

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password) {

        service.register(username, password);
        return "redirect:/";  // After registration → go to login page
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {

        User user = service.login(username, password);

        // Save logged-in user to session
        session.setAttribute("loggedInUser", user.getUsername());

        // Redirect to rooms page
        return "redirect:/rooms";
    }
}
