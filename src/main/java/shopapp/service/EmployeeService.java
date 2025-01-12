package shopapp.service;

import shopapp.repository.EmployeeCredentialsRepository;
import shopapp.repository.EmployeeRepository;
import shopapp.exception.InvalidPasswordException;
import shopapp.model.Employee;
import shopapp.model.EmployeeCredentials;

public class EmployeeService {
  private final EmployeeRepository employeeRepository;

  public EmployeeService() {
    employeeRepository = new EmployeeRepository();
  }

  //
  public Employee authenticate(String username, String password) {
    EmployeeCredentialsRepository employeecCredentialsRepository = new EmployeeCredentialsRepository();
    EmployeeCredentials employeeCredentials = employeecCredentialsRepository.findByUsername(username);

    if (employeeCredentials.getPassword().equals(password)) {
      return employeeCredentials.getEmployee();
    } else {
      throw new InvalidPasswordException("Invalid");
    }
  }

  public Employee getEmployeeByID(Integer id) {
    return employeeRepository.findById(id);
  }

}