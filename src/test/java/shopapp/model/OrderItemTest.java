package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class OrderItemTest {
  @Test
  public void createOrderItem() {
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
    Order order = new Order(1, null, employee, null);
    Item item = new Item(1, "chair", 199f, "blue", 60, 70, 150, null);

    OrderItem orderItem = new OrderItem(1, 3, item, order);

    assertTrue(null != orderItem);
    assertTrue(orderItem.getId() == 1);
    assertTrue(orderItem.getQuantity() == 3);
    assertTrue(orderItem.getItem().getId() == 1);
    assertTrue(orderItem.getItem().getName().equals("chair"));
    assertTrue(orderItem.getOrder().getId() == 1);
    assertTrue(orderItem.getOrder().getEmployee().getId() == 1);
    assertTrue(orderItem.getOrder().getEmployee().getFirstName().equals("Jan"));
  }

  @Test
  public void testTotalWithDifferentQuantity() {
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
    Order order = new Order(1, null, employee, null);
    Item item = new Item(1, "chair", 199f, "blue", 60, 70, 150, null);

    OrderItem orderItem = new OrderItem(1, 5, item, order);

    assertTrue(orderItem.getTotal() == 995f);
  }

  @Test
  public void testTotalWithDifferentPrice() {
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
    Order order = new Order(1, null, employee, null);
    Item item = new Item(1, "table", 299f, "red", 80, 90, 200, null);

    OrderItem orderItem = new OrderItem(1, 2, item, order);

    assertTrue(orderItem.getTotal() == 598f);
  }
}