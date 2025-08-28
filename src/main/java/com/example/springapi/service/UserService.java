
package com.example.springapi.service;

import com.example.springapi.model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;
import java.util.ArrayList;

@Service
public class UserService {

    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(0);
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService() {
        // sample user: user / password = password
        String hashed = passwordEncoder.encode("password");
        User u = new User(idCounter.incrementAndGet(), "user", hashed);
        users.put(u.getUsername(), u);
    }

    public User register(String username, String rawPassword) {
        if (users.containsKey(username)) throw new IllegalArgumentException("Username exists");
        String hashed = passwordEncoder.encode(rawPassword);
        User u = new User(idCounter.incrementAndGet(), username, hashed);
        users.put(username, u);
        return u;
    }

    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }

    public boolean validateCredentials(String username, String rawPassword) {
        User u = users.get(username);
        if (u == null) return false;
        return passwordEncoder.matches(rawPassword, u.getPasswordHash());
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
}
