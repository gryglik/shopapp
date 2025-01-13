package shopapp.repository;

import shopapp.model.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AssignedTaskTest {

  @Test
  public void createAssignedTaskBasic() {
    // Creating employee
    EmployeeRepository er = new EmployeeRepository();
    Employee employee = er.findById(1);
    LocalDate date = LocalDate.parse("2025-01-12");
    // Creating assigned task
    AssignedTaskRepository assignedTaskRepository = new AssignedTaskRepository();
    List<AssignedTask>assignedTasks = assignedTaskRepository.findByEmployeeIDAndDate(employee, date);


    // Accessing assigned tasks
    assertTrue(assignedTasks.get(0).getDateStart().equals(date));
    assertTrue(assignedTasks.get(0).getEmployee().getFirstName().equals("Jan"));
    assertTrue(assignedTasks.get(0).getTask().getTaskName().equals("A"));
  }
  @Test
  public void assignedTaskByMonth() {
    // Creating employee
    EmployeeRepository er = new EmployeeRepository();
    Employee employee = er.findById(1);
    LocalDate date = LocalDate.parse("2025-01-12");

    // Creating assigned task
    AssignedTaskRepository assignedTaskRepository = new AssignedTaskRepository();
    List<AssignedTask>assignedTasks = assignedTaskRepository.findByEmployeeIDAndMonth(employee, date);

    // Accessing assigned tasks
    assertTrue(assignedTasks.get(0).getDateStart().equals(date));
    assertTrue(assignedTasks.get(0).getEmployee().getFirstName().equals("Jan"));
    assertTrue(assignedTasks.get(0).getTask().getTaskName().equals("A"));
  }
}
