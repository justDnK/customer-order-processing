package com.daniel.graduation_project.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.daniel.graduation_project.model.user_models.USER_ROLE;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.model.user_models.UserDto;
import com.daniel.graduation_project.model.user_models.UserDtoInfo;
import com.daniel.graduation_project.service.UserService;

import jakarta.validation.Valid;

@RestController 
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/registration")
    public void createNewUser(
        @RequestBody @Valid UserDto userDto
    ) {
        userService.saveUser(userDto);
    }

    // MANAGER requests 

    // function shows all users
    @GetMapping("/manager/show/users")
    public List<UserDtoInfo> showAllUsers() {
        return userService.showAllUsers();
    }

    // ADMIN requests

    // function make new manager from simple user
    @PutMapping("/admin/make/manager/{id}")
    public void createNewManager(
        @PathVariable Long id
    ) {
        userService.makeNewManager(id);
    }

}
