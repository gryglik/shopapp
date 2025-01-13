package shopapp.repository;

import shopapp.model.*;
// import shopapp.repository.TaskRepository;

import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;

import org.junit.jupiter.api.Test;

public class TaskRepositoryTest {
  @Test
  public void getAllTasks() {
    TaskRepository taskRepository = new TaskRepository();
    List<Task> tasks = taskRepository.getAllTasks();
    // assertTrue(tasks.size() > 0);

    assertTrue(tasks.get(0).getName().equals("A"));
    assertTrue(tasks.get(1).getName().equals("B"));
  }
}
