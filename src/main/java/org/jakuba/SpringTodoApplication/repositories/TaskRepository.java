package org.jakuba.SpringTodoApplication.repositories;

import org.jakuba.SpringTodoApplication.entities.Task;
import org.jakuba.SpringTodoApplication.entities.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

}
