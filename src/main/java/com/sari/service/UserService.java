package com.sari.service;

import com.sari.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public void register(User user) {

        Optional<User> existing = users.stream()
                .filter(u -> u.getUsername().equals(user.getUsername()))
                .findFirst();

        if (existing.isPresent()) {
            throw new RuntimeException("Username already exists!");
        }

        users.add(user);
    }

    public Optional<User> findByUsername(String username) {
        return users.stream().filter(u -> u.getUsername().equals(username)).findFirst();
    }

    public List<User> getUsers() {
        return users;
    }
}