package com.rtmaramreddy.task.mapper;

import com.rtmaramreddy.task.domain.CreateTaskRequest;
import com.rtmaramreddy.task.domain.UpdateTaskRequest;
import com.rtmaramreddy.task.domain.dto.CreateTaskRequestDto;
import com.rtmaramreddy.task.domain.dto.TaskDto;
import com.rtmaramreddy.task.domain.dto.UpdateTaskRequestDto;
import com.rtmaramreddy.task.domain.entity.Task;

public interface TaskMapper {
    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    TaskDto toDto(Task task);
    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

}
