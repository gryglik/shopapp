package shopapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest
{
  @Test
  public void createEmployee() {
    Employee employee = new Employee();

    assertNotNull(employee);
    Position position = new Position();

    employee.setId(null);
    employee.setFirstName("John");
    employee.setLastName("Doe");
    employee.setEmail("john.doe@example.com");
    employee.setPhoneNumber("1234567890");
    employee.setPosition(position);

    assertNull(employee.getId());
    assertEquals("John", employee.getFirstName());
    assertEquals("Doe", employee.getLastName());
    assertEquals("john.doe@example.com", employee.getEmail());
    assertEquals("1234567890", employee.getPhoneNumber());
    assertEquals(position, employee.getPosition());
  }
}
