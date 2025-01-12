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

  public List<AssignedTask> getAssignedTasksByEmoloyeeAndDate(Employee employee, String date) {
    return assignedTaskRepository.findByEmployeeIDAndDate(employee, date);
  }
}
