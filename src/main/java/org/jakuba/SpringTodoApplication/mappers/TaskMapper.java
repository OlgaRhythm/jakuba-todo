package org.jakuba.SpringTodoApplication.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.jakuba.SpringTodoApplication.dto.TaskRequest;
import org.jakuba.SpringTodoApplication.dto.TaskResponse;
import org.jakuba.SpringTodoApplication.entities.Task;

public class TaskMapper {

    private final ObjectMapper objectMapper = new ObjectMapper();

    private TaskResponse mapToResponse(Task task) {
        return objectMapper.convertValue(task, TaskResponse.class);
    }

    private Task mapToEntity(TaskRequest taskRequest) {
        return objectMapper.convertValue(taskRequest, Task.class);
    }
}
