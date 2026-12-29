package com.example.todo.dto;

public record UpdateTodoRequest(
    String title,
    boolean completed
) { }
