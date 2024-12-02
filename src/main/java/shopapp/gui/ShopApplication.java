package shopapp.gui;

import java.util.ArrayList;

import shopapp.model.User;

public class ShopApplication {
  public static void initialize(ArrayList<User> users){
    LoginWindow loginMenu = new LoginWindow();
    loginMenu.start(users);
  }
}
