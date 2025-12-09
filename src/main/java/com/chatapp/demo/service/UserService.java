package com.chatapp.demo.service;

import com.chatapp.demo.model.User;

public interface UserService {
    User register(String username, String password);
    User login(String username, String password);
}
