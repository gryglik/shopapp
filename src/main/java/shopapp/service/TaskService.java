package shopapp.service;

import shopapp.repository.TaskRepository;
import shopapp.model.Task;

import java.util.List;

public class TaskService {
  private final TaskRepository taskRepository;

  public TaskService() {
    taskRepository = new TaskRepository();
  }

  public List<Task> getAllTasks() {
    return taskRepository.getAllTasks();
  }
}
