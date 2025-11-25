package org.jakuba.SpringTodoApplication.dto;

import org.jakuba.SpringTodoApplication.entities.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse (
    Long id,
    String title,
    String description,
    LocalDateTime dueDate,
    TaskStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}