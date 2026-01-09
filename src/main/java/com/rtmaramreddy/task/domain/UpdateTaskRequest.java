package com.rtmaramreddy.task.domain;

import com.rtmaramreddy.task.domain.entity.TaskPriority;
import com.rtmaramreddy.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskStatus status,
        TaskPriority priority
) {
}
