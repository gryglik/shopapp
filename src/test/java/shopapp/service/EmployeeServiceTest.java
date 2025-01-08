package shopapp.service;

import org.junit.jupiter.api.Test;

import shopapp.exception.InvalidPasswordException;
import shopapp.exception.EmployeeNotFoundException;
import shopapp.model.*;

import static org.junit.jupiter.api.Assertions.*;


public class EmployeeServiceTest {
  @Test
  public void authenticateTestBasic() {
    EmployeeService employeeService = new EmployeeService();
    Employee employee = employeeService.authenticate("user1", "pass1");

    assertEquals("user1", employee.getLogin());
    assertEquals(1, (int) employee.getId());
  }

  @Test
  public void authenticateWrongLoginOrPassword() {
    EmployeeService employeeService = new EmployeeService();
    assertThrows(EmployeeNotFoundException.class, () -> employeeService.authenticate("nouser", "pass1"));
    assertThrows(InvalidPasswordException.class, () -> employeeService.authenticate("user1", "nopass"));
  }
}
