package com.example.ecommerce.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;


@Service
public class UserService{
    private final UserRepository userRepo;
    
    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public String registerUser(User user) {
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            return "User already exists!";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);
        return "User registered successfully!";
    }
    
    public Optional<User> login(String identifier, String password){
        Optional<User> u = userRepo.findByUsername(identifier);
        if (u.isEmpty()) {
            u = userRepo.findByEmail(identifier);
        }
        if(u.isPresent() && passwordEncoder.matches(password, u.get().getPassword())){
            return u;
        }
        return Optional.empty();
    }

}