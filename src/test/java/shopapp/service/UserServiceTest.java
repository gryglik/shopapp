package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.exception.InvalidPasswordException;
import shopapp.exception.UserNotFoundException;
import shopapp.model.*;


public class UserServiceTest {
  @Test
  public void authenticateTestBasic() {
    UserService userService = new UserService();
    User user = userService.authenticate("user1", "pass1");

    assertTrue(user.getLogin().equals("user1"));
    assertTrue(user.getId() == 1);
  }

  @Test
  public void authenticateWrongLoginOrPassword() {
    UserService userService = new UserService();
    assertThrows(UserNotFoundException.class, () -> userService.authenticate("nouser", "pass1"));
    assertThrows(InvalidPasswordException.class, () -> userService.authenticate("user1", "nopass"));
  }
}
