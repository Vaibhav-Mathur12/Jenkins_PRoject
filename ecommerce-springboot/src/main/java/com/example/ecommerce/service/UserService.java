package com.example.ecommerce.service;

import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public User loginUser(User user) {
        // Simple login logic for demo (replace with real authentication in production)
        Optional<User> found = userRepository.findByUsernameAndPassword(user.getUsername(), user.getPassword());
        return found.orElse(null);
    }

    public Optional<User> getUserProfile(Long id) {
        return userRepository.findById(id);
    }

    public User updateUserProfile(Long id, User userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setUsername(userDetails.getUsername());
            user.setPassword(userDetails.getPassword());
            user.setEmail(userDetails.getEmail());
            return userRepository.save(user);
        }).orElse(null);
    }
}