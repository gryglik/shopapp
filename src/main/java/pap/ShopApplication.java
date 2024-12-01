package pap;

import java.util.ArrayList;

public class ShopApplication {
  public static void initialize(ArrayList<User> users){
    LoginWindow loginMenu = new LoginWindow();
    loginMenu.start(users);
  }
}
