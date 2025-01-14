package shopapp.repository;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import shopapp.model.Employee;

public class EmployeeRepositoryTest {
  @Test
  public void findByIdBasic() {
    EmployeeRepository employeeRepository = new EmployeeRepository();

    Employee employee = employeeRepository.findById(1);

    employee.setEmail("kowalski.jan@example.com");
    employeeRepository.update(employee);

    Employee fetchedEmployee = employeeRepository.findById(1);
    assertEquals("kowalski.jan@example.com", fetchedEmployee.getEmail());
  }

  @Test
  public void findAllBasic() {
    EmployeeRepository employeeRepository = new EmployeeRepository();
    List<Employee> employees = employeeRepository.findAll();
    assertEquals(3, employees.size());
    assertEquals(employees.get(0).getFirstName(), "Jan");
    assertEquals(employees.get(1).getFirstName(), "Edyta");
    assertEquals(employees.get(2).getFirstName(), "Anna");
  }
}
