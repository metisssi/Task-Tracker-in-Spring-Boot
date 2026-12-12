package com.devtiro.task.domain.mappers;

import com.devtiro.task.domain.dto.TaskDto;
import com.devtiro.task.domain.enteties.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);



}
