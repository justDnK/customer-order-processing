package com.daniel.graduation_project.model.user_models;

public record UserDtoInfo(
    Long id,
    String name,
    String email,
    USER_ROLE role
) {}
