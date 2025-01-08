package shopapp.repository;

import shopapp.exception.EmployeeNotFoundException;
import shopapp.model.Employee;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeRepositoryTest {
  @Test
  public void findByLoginBasic() {
    EmployeeRepository employeeRepository = new EmployeeRepository();

    Employee employee = employeeRepository.findByLogin("user1");

    assertEquals("user1", employee.getLogin());
    assertEquals("pass1", employee.getPassword());
  }

  @Test
  public void findByemployeenameNoemployee() {
    EmployeeRepository EmployeeRepository = new EmployeeRepository();

    assertThrows(EmployeeNotFoundException.class, () -> EmployeeRepository.findByLogin("noemployee"));
  }

}
