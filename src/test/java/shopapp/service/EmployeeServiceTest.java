package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.exception.EmployeeNotFoundException;
import shopapp.exception.InvalidPasswordException;
import shopapp.model.Employee;


public class EmployeeServiceTest {
  @Test
  public void authenticateTestBasic() {
    EmployeeService employeeService = new EmployeeService();
    Employee employee = employeeService.authenticate("1", "1");

    assertEquals("Jan", employee.getFirstName());
    assertEquals("Kowalski", employee.getLastName());
    //TO FIX
    System.out.println(employee.getEmail());
    //assertEquals("123@123.pl", employee.getEmail());
    assertEquals("123456789", employee.getPhoneNumber());
  }

  @Test
  public void authenticateWrongLoginOrPassword() {
    EmployeeService employeeService = new EmployeeService();
    assertThrows(EmployeeNotFoundException.class, () -> employeeService.authenticate("nouser", "pass1"));
    assertThrows(InvalidPasswordException.class, () -> employeeService.authenticate("1", "nopass"));
  }

  @Test
  public void updateTestBasic() {
    EmployeeService employeeService = new EmployeeService();
    Employee employee = employeeService.authenticate("1", "1");

    employee.setEmail("123@123.pl");
    employeeService.update(employee);

    assertEquals("123@123.pl", employee.getEmail());
  }
}
