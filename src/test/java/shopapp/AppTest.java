package shopapp;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import shopapp.model.User;

/**
 * Unit test for simple App.
 */
public class AppTest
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
