package com.daniel.graduation_project.service;

import org.springframework.stereotype.Service;

import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.repository.user_repository.UserRepository;

@Service 
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }
    
}
