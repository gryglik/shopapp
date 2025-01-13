package shopapp.service;

import shopapp.repository.AssignedTaskRepository;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;

import java.util.List;

public class AssignedTaskService {
  private final AssignedTaskRepository assignedTaskRepository;

  public AssignedTaskService() {
    assignedTaskRepository = new AssignedTaskRepository();
  }

  public List<AssignedTask> getAssignedTasksByEmployeeAndDate(Employee employee, String date) {
    return assignedTaskRepository.findByEmployeeIDAndDate(employee, date);
  }

  public List<AssignedTask> getAssignedTasksByEmployeeAndMonth(Employee employee, String date) {
    return assignedTaskRepository.findByEmployeeIDAndMonth(employee, date);
  }
}
