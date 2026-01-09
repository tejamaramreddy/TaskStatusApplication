package com.rtmaramreddy.task.exception;

import com.rtmaramreddy.task.domain.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.UUID;

public class TaskNotFoundException extends RuntimeException {
    public static final String ERROR_MESSAGE = "Task with ID '%s' does not exist";
     private final UUID id;

     public TaskNotFoundException(UUID id) {
         super(String.format(ERROR_MESSAGE, id));
         this.id = id;
     }

     public UUID getId() {
         return id;
     }

     @ExceptionHandler(TaskNotFoundException.class)
     public ResponseEntity<ErrorResponseDto> handleException(
             TaskNotFoundException ex
     ){
         ErrorResponseDto errorResponseDto = new ErrorResponseDto(
           String.format("Task with ID '%s' does not exist", ex.getId())
         );

         return new ResponseEntity<>(errorResponseDto, HttpStatus.BAD_REQUEST);
     }
}
