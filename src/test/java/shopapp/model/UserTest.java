package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class UserTest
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
  public void createUser() {
    User user = new User();
    user.setLogin("login");
    user.setPassword("password");

    assertTrue(user.getLogin().equals("login"));
    assertTrue(user.getPassword().equals("password"));
  }
}
