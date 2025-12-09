package com.chatapp.demo.service.impl;

import com.chatapp.demo.model.User;
import com.chatapp.demo.repository.UserRepository;
import com.chatapp.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public User register(String username, String password) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        return repo.save(u);
    }

    @Override
    public User login(String username, String password) {
        User user = repo.findByUsername(username);
        if (user == null || !encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        return user;
    }
}
