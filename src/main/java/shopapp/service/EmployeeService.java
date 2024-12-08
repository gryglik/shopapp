package shopapp.service;

import shopapp.repository.EmployeeRepository;
import shopapp.exception.InvalidPasswordException;
import shopapp.model.Employee;

public class EmployeeService {
  private final EmployeeRepository EmployeeRepository;

  public EmployeeService() {
    EmployeeRepository = new EmployeeRepository();
  }

  public Employee authenticate(String login, String password) {
    Employee employee = EmployeeRepository.findByLogin(login);
    if (employee.getPassword().equals(password)) {
      return employee;
    } else {
      throw new InvalidPasswordException("Invalid password");
    }
  }
}