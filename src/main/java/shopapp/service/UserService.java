package shopapp.service;

import shopapp.repository.UserRepository;
import shopapp.exception.InvalidPasswordException;
import shopapp.model.User;

public class UserService {
  private final UserRepository userRepository;

  public UserService() {
    userRepository = new UserRepository();
  }

  public User authenticate(String login, String password) {
    User user = userRepository.findByUsername(login);
    if (user.getPassword().equals(password)) {
      return user;
    } else {
      throw new InvalidPasswordException("Invalid password");
    }
  }
}