package shopapp.model;

import org.junit.jupiter.api.Test;

import shopapp.model.Order.OrderStatus;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {
  @Test
  public void createOrder() {
    Position position = new Position(1, "Sprzedawca", 6000, 7000);
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789", position);
    Order order = new Order(1, OrderStatus.NEW,  employee);

    assertNotNull(order);
    assertEquals(1, (int) order.getId());
    assertSame(OrderStatus.NEW, order.getStatus());
    assertEquals(1, (int) order.getEmployee().getId());
    assertEquals("Jan", order.getEmployee().getFirstName());
    assertEquals("Kowalski", order.getEmployee().getLastName());
    assertEquals("jan.kowalski@example.com", order.getEmployee().getEmail());
    assertEquals("123456789", order.getEmployee().getPhoneNumber());
    assertEquals(order.getEmployee().getPosition(), position);
  }
}
