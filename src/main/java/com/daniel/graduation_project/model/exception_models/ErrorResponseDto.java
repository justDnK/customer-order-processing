package com.daniel.graduation_project.model.exception_models;

import java.time.LocalDateTime;

public record ErrorResponseDto(
    String message,
    String detailedMessage,
    LocalDateTime errorTime
) {
    
}
