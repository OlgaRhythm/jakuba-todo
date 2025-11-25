package org.jakuba.SpringTodoApplication.dto;

import org.jakuba.SpringTodoApplication.entities.TaskStatus;

import java.time.LocalDateTime;

public record TaskRequest (
    String title,
    String description,
    LocalDateTime dueDate,
    TaskStatus status
) {}
