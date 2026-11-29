package com.daniel.graduation_project.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.daniel.graduation_project.model.user_models.USER_ROLE;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.model.user_models.UserDto;
import com.daniel.graduation_project.repository.user_repository.UserRepository;

@Service 
public class UserService {

    private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void saveUser(UserDto userDto) {
        User user = new User(
            userDto.name(),
            userDto.password(),
            userDto.email(),
            USER_ROLE.ROLE_USER
        );

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);
    }
    
}
