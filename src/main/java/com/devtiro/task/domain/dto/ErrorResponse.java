package com.devtiro.task.domain.dto;

public record ErrorResponse(
        int status,
        String message,
        String details
) {
}


