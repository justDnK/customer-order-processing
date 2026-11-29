package com.daniel.graduation_project.model.user_models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserDto(

    @NotBlank 
    String name,

    @NotBlank 
    String password,

    @NotBlank 
    @Email 
    String email
) {}
