package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class OrderTest {
  @Test
  public void createOrder() {
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
    Order order = new Order(1, employee);

    assertTrue(null != order);
    assertTrue(order.getId() == 1);
    assertTrue(order.getEmployee().getId() == 1);
    assertTrue(order.getEmployee().getFirstName().equals("Jan"));
    assertTrue(order.getEmployee().getLastName().equals("Kowalski"));
    assertTrue(order.getEmployee().getEmail().equals("jan.kowalski@example.com"));
    assertTrue(order.getEmployee().getPhoneNumber().equals("123456789"));
  }
}
