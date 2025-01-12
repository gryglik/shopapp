package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import shopapp.model.Employee;

public class EmployeeRepositoryTest {
  @Test
  public void findByIdBasic() {
    EmployeeRepository employeeRepository = new EmployeeRepository();

    Employee employee = employeeRepository.findById(1);
    assertEquals("jan.kowalski@example.com", employee.getEmail());

    employee.setEmail("kowalski.jan@example.com");
    employeeRepository.update(employee);

    Employee fetchedEmployee = employeeRepository.findById(1);
    assertEquals("kowalski.jan@example.com", fetchedEmployee.getEmail());
  }
}
