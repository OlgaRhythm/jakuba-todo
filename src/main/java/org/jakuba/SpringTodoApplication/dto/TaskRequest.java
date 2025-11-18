package org.jakuba.SpringTodoApplication.dto;

import lombok.Data;
import org.jakuba.SpringTodoApplication.entities.TaskStatus;

import java.time.LocalDateTime;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private TaskStatus status;
}
