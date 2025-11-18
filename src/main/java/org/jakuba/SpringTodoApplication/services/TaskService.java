package org.jakuba.SpringTodoApplication.services;

import org.jakuba.SpringTodoApplication.dto.TaskRequest;
import org.jakuba.SpringTodoApplication.dto.TaskResponse;
import org.jakuba.SpringTodoApplication.entities.TaskStatus;

import java.util.List;

public interface TaskService {
    List<TaskResponse> findAll();
    List<TaskResponse> findByStatus(TaskStatus status);

    TaskResponse findById(Long id);
    TaskResponse create(TaskRequest taskRequest);
    TaskResponse update(Long id, TaskRequest taskRequest);
    void delete(Long id);
}