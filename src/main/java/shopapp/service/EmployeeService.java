package shopapp.service;

import java.util.List;
import shopapp.exception.InvalidPasswordException;
import shopapp.model.Employee;
import shopapp.model.EmployeeCredentials;
import shopapp.repository.EmployeeCredentialsRepository;
import shopapp.repository.EmployeeRepository;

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

  public Employee getEmployeeByID(int id) {
    return employeeRepository.findById(id);
  }

  public List<Employee> getAllEmployees() {
    return employeeRepository.findAll();
  }

  public void update(Employee employee) {
    employeeRepository.update(employee);
  }
}