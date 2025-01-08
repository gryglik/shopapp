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

    assertTrue(employee.getFirstName().equals("Jan"));
    assertTrue(employee.getLastName().equals("Kowalski"));
    assertTrue(employee.getEmail().equals("jan.kowalski@example.com"));
    assertTrue(employee.getPhoneNumber().equals("123456789"));
  }

  @Test
  public void authenticateWrongLoginOrPassword() {
    EmployeeService employeeService = new EmployeeService();
    assertThrows(EmployeeNotFoundException.class, () -> employeeService.authenticate("nouser", "pass1"));
    assertThrows(InvalidPasswordException.class, () -> employeeService.authenticate("user1", "nopass"));
  }
}
