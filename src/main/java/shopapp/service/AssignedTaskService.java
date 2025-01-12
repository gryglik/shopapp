package shopapp.service;

import shopapp.repository.AssignedTaskRepository;
import shopapp.model.AssignedTask;
import java.util.List;

public class AssignedTaskService {
  private final AssignedTaskRepository assignedTaskRepository;

  public AssignedTaskService() {
    assignedTaskRepository = new AssignedTaskRepository();
  }

  // public AssignedTask getAssignedTaskByID(Integer id) {
  //   return assignedTaskRepository.findById(id);
  // }

  // public List<AssignedTask> getAllAssignedTasks() {
  //   return assignedTaskRepository.findAll();
  // }

  // public List<AssignedTask> getAssignedTasksByEmployeeID(Integer id) {
  //   return assignedTaskRepository.findByEmployeeID(id);
  // }

  public List<AssignedTask> getAssignedTasksByEmoloyeeAndDate(Integer employeeId, String date) {
    return assignedTaskRepository.findByEmployeeIDAndDate(employeeId, date);
  }
}
