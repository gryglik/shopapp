package shopapp.repository;
import javafx.collections.FXCollections;
import java.util.ArrayList;
import java.util.Arrays;

import javafx.collections.ObservableList;
import shopapp.model.hoursTasks;
import shopapp.model.Employee;
import shopapp.model.Item;

public class PublicVariables {
  public static ArrayList<Employee> users = new ArrayList<>(Arrays.asList(new Employee(0, "admin", "admin"), new Employee(1, "mati", "mati")));
  public static ObservableList<Item> warehouse =  FXCollections.observableArrayList(new Item(0, "TEODORES Chair", "Dining Chair", 149, "blue", 54, 46, 80),
  new Item(1, "JANINGE Chair", "Dining Chair", 199, "white", 46, 50, 76));
  public static ObservableList<hoursTasks> hoursTasksList = FXCollections.observableArrayList
    (new hoursTasks(0, "10-12-2024",
    " ", " ", " ta", "sk", "kk", " ",
    " ", " ", " ta", "sk", "kk", " ",
    " ", " ", " ta", "sk", " "),
    new hoursTasks(1, "11-12-2024",
    " ", " ", " ta", "sk", "kk", " ",
    " ", "wl", " gg", "wc", "q", " ",
    " ", " ", " gg", "sk", " ")
    );

}
