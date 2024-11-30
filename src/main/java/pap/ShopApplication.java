package pap;

import java.util.ArrayList;

public class ShopApplication {
  public static void initialize(ArrayList<User> users){
    LoginMenu loginMenu = new LoginMenu();
    loginMenu.start(users);
  }
}
