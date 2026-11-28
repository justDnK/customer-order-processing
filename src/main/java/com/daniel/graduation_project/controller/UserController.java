package com.daniel.graduation_project.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.daniel.graduation_project.model.user_models.USER_ROLE;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.service.UserService;

@RestController 
public class UserController {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/registration")
    public void createNewUser(
        @RequestBody User user
    ) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setUserRole(USER_ROLE.ROLE_USER);
        userService.saveUser(user);
    }

    @GetMapping("/")
    public String testMessage() {
        return "hello user";
    }


}
