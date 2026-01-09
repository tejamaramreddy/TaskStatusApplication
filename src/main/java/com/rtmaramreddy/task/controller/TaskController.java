package com.rtmaramreddy.task.controller;

import com.rtmaramreddy.task.domain.CreateTaskRequest;
import com.rtmaramreddy.task.domain.UpdateTaskRequest;
import com.rtmaramreddy.task.domain.dto.CreateTaskRequestDto;
import com.rtmaramreddy.task.domain.dto.TaskDto;
import com.rtmaramreddy.task.domain.dto.UpdateTaskRequestDto;
import com.rtmaramreddy.task.domain.entity.Task;
import com.rtmaramreddy.task.mapper.TaskMapper;
import com.rtmaramreddy.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {
    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService,  TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskDto> createTask(
            @Valid @RequestBody CreateTaskRequestDto createTaskRequestDto) {
        CreateTaskRequest taskToCreate = taskMapper.fromDto(createTaskRequestDto);

        Task createdTask = taskService.createTask(taskToCreate);

        TaskDto createdTaskDto = taskMapper.toDto(createdTask);

        return new ResponseEntity<>(createdTaskDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> listTasks(){
        List<Task> tasks = taskService.listTasks();
        List<TaskDto> list = tasks.stream().map(taskMapper::toDto).toList();
        return ResponseEntity.ok(list);
    }

    @PutMapping(path = "/{taskId}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable UUID taskId,
                                              @Valid @RequestBody UpdateTaskRequestDto updateTaskRequestDto){


        UpdateTaskRequest updateTaskRequest = taskMapper.fromDto(updateTaskRequestDto);

        Task updatedTask = taskService.updateTask(taskId, updateTaskRequest);

        TaskDto taskMapperDto = taskMapper.toDto(updatedTask);

        return ResponseEntity.ok(taskMapperDto);

    }

    @DeleteMapping(path = "/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID taskId) {
        taskService.deleteTask(taskId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
