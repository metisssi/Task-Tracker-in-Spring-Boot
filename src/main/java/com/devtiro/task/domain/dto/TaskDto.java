package com.devtiro.task.domain.dto;

import com.devtiro.task.domain.enteties.TaskPriority;
import com.devtiro.task.domain.enteties.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;


public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {


}
