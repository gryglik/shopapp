package shopapp.repository;

import shopapp.model.User;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class UserRepositoryTest {
  @Test
  public void findByUsernameBasic() {
    UserRepository uRep = new UserRepository();

    User user = uRep.findByUsername("user1");
    
    assertTrue(user.getLogin().equals("user1"));
    assertTrue(user.getPassword().equals("pass1"));
  }

}
