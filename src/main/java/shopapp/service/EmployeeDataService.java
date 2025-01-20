package shopapp.service;

import shopapp.model.Employee;
import shopapp.model.EmployeeData;
import shopapp.repository.EmployeeDataRepository;;

public class EmployeeDataService {
  private final EmployeeDataRepository edr;

  public EmployeeDataService() {
    edr = new EmployeeDataRepository();
  }

  public EmployeeData getEmployeeData(Employee employee) {
    return edr.findByEmployeeId(employee);
  }
}
