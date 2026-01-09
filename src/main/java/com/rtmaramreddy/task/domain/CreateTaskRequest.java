package com.rtmaramreddy.task.domain;

import com.rtmaramreddy.task.domain.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(String title,
                                String description,
                                LocalDate dueDate,
                                TaskPriority priority) {
}
