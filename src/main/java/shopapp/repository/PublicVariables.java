package shopapp.repository;
import javafx.collections.FXCollections;
import java.util.ArrayList;
import java.util.Arrays;

import javafx.collections.ObservableList;
import shopapp.model.hoursTasks;
import shopapp.model.Employee;

public class PublicVariables {
  // public static ArrayList<Employee> users = new ArrayList<>(Arrays.asList(new Employee(0, "admin", "admin"), new Employee(1, "mati", "mati")));
  public static ObservableList<hoursTasks> hoursTasksList = FXCollections.observableArrayList
    (new hoursTasks(0, "10-12-2024",
    "", "", "A", "A", "B", "BR",
    "A", "B", "B", "B", "B", "C",
    "", "", "", "", ""),
    new hoursTasks(1, "11-12-2024",
    " ", "", "C", "C", "A", "B",
    "BR", "B", "B", "C", "A", "",
    "", "", "", "", "")
    );

}
