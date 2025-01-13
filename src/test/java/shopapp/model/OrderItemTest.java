package shopapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderItemTest {
  @Test
  public void createOrderItem() {
    Position position = new Position(1, "Sprzedawca", 6000, 7000);
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789", position);
    Order order = new Order(1, null, employee);
    Item item = new Item(1, "chair", 199f, "blue", 60, 70, 150, null);

    OrderItem orderItem = new OrderItem(1, 3, item, order);

    assertNotNull(orderItem);
    assertEquals(1, (int) orderItem.getId());
    assertEquals(3, (int) orderItem.getQuantity());
    assertEquals(1, (int) orderItem.getItem().getId());
    assertEquals("chair", orderItem.getItem().getName());
    assertEquals(1, (int) orderItem.getOrder().getId());
    assertEquals(1, (int) orderItem.getOrder().getEmployee().getId());
    assertEquals("Jan", orderItem.getOrder().getEmployee().getFirstName());
  }
}
