package shopapp.service;

import shopapp.repository.AssignedTaskRepository;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;

import java.time.LocalDate;
import java.util.List;

public class AssignedTaskService {
  private final AssignedTaskRepository assignedTaskRepository;

  public AssignedTaskService() {
    assignedTaskRepository = new AssignedTaskRepository();
  }

  public List<AssignedTask> getAssignedTasksByEmployeeAndDate(Employee employee, LocalDate date) {
    return assignedTaskRepository.findByEmployeeIDAndDate(employee, date);
  }

  public List<AssignedTask> getAssignedTasksByEmployeeAndMonth(Employee employee, LocalDate date) {
    return assignedTaskRepository.findByEmployeeIDAndMonth(employee, date);
  }

  public void create(AssignedTask assignedTask) {
    assignedTaskRepository.create(assignedTask);
  }
}
