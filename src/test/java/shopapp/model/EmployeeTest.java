package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class EmployeeTest
{
  @Test
  public void createEmployee() {
    Employee employee = new Employee();

    assertTrue(employee != null);

    employee.setId(null);
    employee.setFirstName("John");
    employee.setLastName("Doe");
    employee.setEmail("john.doe@example.com");
    employee.setPhoneNumber("1234567890");

    assertTrue(employee.getId() == null);
    assertTrue(employee.getFirstName().equals("John"));
    assertTrue(employee.getLastName().equals("Doe"));
    assertTrue(employee.getEmail().equals("john.doe@example.com"));
    assertTrue(employee.getPhoneNumber().equals("1234567890"));
  }
}
