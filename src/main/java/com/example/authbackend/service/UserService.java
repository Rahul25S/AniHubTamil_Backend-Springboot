package com.example.authbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.authbackend.model.User;
import com.example.authbackend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // ==================
    // SIGNUP
    // ==================
    public User register(User user) {
        return repo.save(user);
    }

    // ==================
    // LOGIN
    // ==================
    public User login(String email, String password) {

        User user = repo.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;   // success
        }

        return null;  // fail
    }
 // ==================
 // PROFILE
 // ==================
 public User getUserByEmail(String email) {
     return repo.findByEmail(email);
 }

}
