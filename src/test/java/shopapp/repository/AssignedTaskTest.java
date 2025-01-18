package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import shopapp.model.Task;
import shopapp.service.TaskService;

public class AssignedTaskTest {

  @Test
  public void createAssignedTaskBasic() {
    // Creating employee
    EmployeeRepository er = new EmployeeRepository();
    Employee employee = er.findById(1);
    LocalDate date = LocalDate.parse("2025-01-14");

    // Creating assigned task
    AssignedTaskRepository assignedTaskRepository = new AssignedTaskRepository();
    List<AssignedTask>assignedTasks = assignedTaskRepository.findByEmployeeIDAndDate(employee, date);

    // Accessing assigned tasks
    assertTrue(assignedTasks.get(0).getDateStart().equals(date));
    assertTrue(assignedTasks.get(0).getEmployee().getFirstName().equals("Jan"));
    assertTrue(assignedTasks.get(0).getTask().getName().equals("A"));
  }
  @Test
  public void assignedTaskByMonth() {
    // Creating employee
    EmployeeRepository er = new EmployeeRepository();
    Employee employee = er.findById(1);
    LocalDate date = LocalDate.parse("2025-01-14");

    // Creating assigned task
    AssignedTaskRepository assignedTaskRepository = new AssignedTaskRepository();
    List<AssignedTask>assignedTasks = assignedTaskRepository.findByEmployeeIDAndMonth(employee, date);

    // Accessing assigned tasks
    assertTrue(assignedTasks.get(0).getDateStart().equals(date));
    assertTrue(assignedTasks.get(0).getEmployee().getFirstName().equals("Jan"));
    assertTrue(assignedTasks.get(0).getTask().getName().equals("A"));
  }

  @Test
  public void createAssignedTask() {
    // Creating employee
    EmployeeRepository er = new EmployeeRepository();
    Employee employee = er.findById(1);
    LocalDate date = LocalDate.parse("2025-01-12");

    // Creating assigned task
    AssignedTaskRepository assignedTaskRepository = new AssignedTaskRepository();
    // List<AssignedTask>assignedTasks = assignedTaskRepository.findByEmployeeIDAndDate(employee, date);
    TaskService taskService = new TaskService();
    List<Task> tasks = taskService.getAllTasks();
    Task taskA = tasks.get(0);
    assertTrue(taskA.getName().equals("A"));

    AssignedTask newATask = new AssignedTask(null, employee, taskA, date, 8, 8);
    assignedTaskRepository.create(newATask);

    List<AssignedTask>assignedTasks = assignedTaskRepository.findByEmployeeIDAndDate(employee, date);

    // Accessing assigned tasks
    Integer idx = assignedTasks.size() - 1;
    assertTrue(assignedTasks.get(idx).getDateStart().equals(date));
    assertTrue(assignedTasks.get(idx).getEmployee().getFirstName().equals("Jan"));
    assertTrue(assignedTasks.get(idx).getTask().getName().equals("A"));
    assertTrue(assignedTasks.get(idx).getHours() == 8);
    assertTrue(assignedTasks.get(idx).getStartHour() == 8);
  }
}
