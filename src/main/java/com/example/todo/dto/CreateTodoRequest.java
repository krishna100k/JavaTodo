package com.example.todo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record CreateTodoRequest (
        @NotBlank(message = "Title is required")
        String title
){}
