package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class EmployeeTest
{
    /**
     * Rigorous Test :-)
     */
  @Test
  public void shouldAnswerWithTrue()
  {
      assertTrue( true );
  }

  @Test
  public void createEmployee() {
    Employee employee = new Employee();
    employee.setLogin("login");
    employee.setPassword("password");

    assertTrue(employee.getLogin().equals("login"));
    assertTrue(employee.getPassword().equals("password"));
  }
}
