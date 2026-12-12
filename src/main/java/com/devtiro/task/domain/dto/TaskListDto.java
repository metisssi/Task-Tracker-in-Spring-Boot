package com.devtiro.task.domain.dto;

import java.util.UUID;

public record TaskListDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}