package shopapp.repository;

import shopapp.exception.EmployeeNotFoundException;
import shopapp.model.Employee;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class EmployeeRepositoryTest {
  @Test
  public void findByLoginBasic() {
    EmployeeRepository employeeRepository = new EmployeeRepository();

    Employee employee = employeeRepository.findByLogin("user1");

    assertTrue(employee.getLogin().equals("user1"));
    assertTrue(employee.getPassword().equals("pass1"));
  }

  @Test
  public void findByemployeenameNoemployee() {
    EmployeeRepository EmployeeRepository = new EmployeeRepository();

    assertThrows(EmployeeNotFoundException.class, () -> EmployeeRepository.findByLogin("noemployee"));
  }

}
