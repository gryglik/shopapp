package shopapp.repository;

import java.util.ArrayList;
import java.util.Arrays;

import shopapp.model.User;

public class PublicVariables {
  public static ArrayList<User> users = new ArrayList<>(Arrays.asList(new User(0, "admin", "admin"), new User(1, "mati", "mati")));
}
