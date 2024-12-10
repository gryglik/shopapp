package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.exception.InvalidPasswordException;
import shopapp.exception.EmployeeNotFoundException;
import shopapp.model.*;


public class EmployeeServiceTest {
  @Test
  public void authenticateTestBasic() {
    EmployeeService employeeService = new EmployeeService();
    Employee employee = employeeService.authenticate("user1", "pass1");

    assertTrue(employee.getLogin().equals("user1"));
    assertTrue(employee.getId() == 1);
  }

  @Test
  public void authenticateWrongLoginOrPassword() {
    EmployeeService employeeService = new EmployeeService();
    assertThrows(EmployeeNotFoundException.class, () -> employeeService.authenticate("nouser", "pass1"));
    assertThrows(InvalidPasswordException.class, () -> employeeService.authenticate("user1", "nopass"));
  }
}
