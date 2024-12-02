package shopapp.repository;

import java.util.ArrayList;
import java.util.Arrays;

import shopapp.model.User;

public class PublicVariables {
  public static ArrayList<User> users = new ArrayList<>(Arrays.asList(new User("admin", "admin"), new User("mati", "mati")));
}
