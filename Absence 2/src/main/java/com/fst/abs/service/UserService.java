package com.fst.abs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fst.abs.entities.User;
import com.fst.abs.repositories.UserRepository;



import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    // Register
    public User register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }
        return userRepository.save(user);
    }
    
    // Login
    public User login(String email, String motDePasse) {
        Optional<User> user = userRepository.findByEmail(email);
        
        if (user.isPresent() && user.get().getMotDePasse().equals(motDePasse)) {
            return user.get();
        }
        
        throw new RuntimeException("Email ou mot de passe incorrect");
    }
}