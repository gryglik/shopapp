package shopapp.repository;

import shopapp.exception.UserNotFoundException;
import shopapp.model.User;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class UserRepositoryTest {
  @Test
  public void findByUsernameBasic() {
    UserRepository userRepository = new UserRepository();

    User user = userRepository.findByUsername("user1");

    assertTrue(user.getLogin().equals("user1"));
    assertTrue(user.getPassword().equals("pass1"));
  }

  @Test
  public void findByUsernameNoUser() {
    UserRepository userRepository = new UserRepository();

    assertThrows(UserNotFoundException.class, () -> userRepository.findByUsername("nouser"));
  }

}
