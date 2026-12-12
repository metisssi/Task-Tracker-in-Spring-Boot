package com.devtiro.task.domain.mappers;

import com.devtiro.task.domain.dto.TaskListDto;
import com.devtiro.task.domain.enteties.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}