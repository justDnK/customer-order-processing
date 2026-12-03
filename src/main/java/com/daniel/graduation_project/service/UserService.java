package com.daniel.graduation_project.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.daniel.graduation_project.model.user_models.USER_ROLE;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.model.user_models.UserDto;
import com.daniel.graduation_project.model.user_models.UserDtoInfo;
import com.daniel.graduation_project.repository.user_repository.UserRepository;

import jakarta.transaction.Transactional;

@Service 
public class UserService {

    private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional 
    public void saveUser(UserDto userDto) {

        if(userRepository.existsByEmail(userDto.email())) {
            throw new IllegalArgumentException("error: This email is already in use");
        } else {
            
            User user = new User(
                userDto.name(),
                userDto.email(),
                userDto.password(),
                USER_ROLE.ROLE_USER,
                false
            );

            user.setPassword(passwordEncoder.encode(user.getPassword()));

            userRepository.save(user);
        }
    }

    // MANAGER functions

    public List<UserDtoInfo> showAllUsers() {
        List<User> users_db = userRepository.findAll();

        List<UserDtoInfo> users = users_db.stream()
            .map(user -> new UserDtoInfo(
                user.getId(), 
                user.getName(), 
                user.getEmail(), 
                user.getUserRole()
            ))
            .toList();

        return users;
    }

    


    // ADMIN functions 

    public void makeNewManager(Long id) {
        if(!userRepository.existsById(id)) {
            throw new IllegalArgumentException("error: Id does not exist !");
        }

        User userToManager = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("error"));

        userToManager.setUserRole(USER_ROLE.ROLE_MANAGER);
        userRepository.save(userToManager);
    }


    
}
