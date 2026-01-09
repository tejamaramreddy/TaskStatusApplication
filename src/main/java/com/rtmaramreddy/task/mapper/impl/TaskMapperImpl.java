package com.rtmaramreddy.task.mapper.impl;

import com.rtmaramreddy.task.domain.CreateTaskRequest;
import com.rtmaramreddy.task.domain.UpdateTaskRequest;
import com.rtmaramreddy.task.domain.dto.CreateTaskRequestDto;
import com.rtmaramreddy.task.domain.dto.TaskDto;
import com.rtmaramreddy.task.domain.dto.UpdateTaskRequestDto;
import com.rtmaramreddy.task.domain.entity.Task;
import com.rtmaramreddy.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {
    @Override
    public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {
        return new CreateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority()
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        if(null == task){
            return null;
        }
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }

    @Override
    public UpdateTaskRequest fromDto(UpdateTaskRequestDto dto) {
        return new UpdateTaskRequest(dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.status(),
                dto.priority()
                );
    }
}
