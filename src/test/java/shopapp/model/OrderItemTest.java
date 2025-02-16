package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class OrderItemTest {
  @Test
  public void createOrderItem() {
    Position position = new Position(1, "Sprzedawca", 6000, 7000);
    Address address = new Address(1, "Mleczna", "Warszawa", "00-001");
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789", 7000, address, position);
    LocalDate date = LocalDate.of(2025, 1, 14);
    Order order = new Order(1, null, date, employee, null, null);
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
  // TODO: fix the test
  // @Test
  // public void testTotalWithDifferentQuantity() {
  //   Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
  //   Order order = new Order(1, null, employee, null);
  //   Item item = new Item(1, "chair", 199f, "blue", 60, 70, 150, null);

  //   OrderItem orderItem = new OrderItem(1, 5, item, order);

  //   assertTrue(orderItem.getTotal() == 995f);
  // }

  // @Test
  // public void testTotalWithDifferentPrice() {
  //   Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
  //   Order order = new Order(1, null, employee, null);
  //   Item item = new Item(1, "table", 299f, "red", 80, 90, 200, null);

  //   OrderItem orderItem = new OrderItem(1, 2, item, order);

  //   assertTrue(orderItem.getTotal() == 598f);
  // }
}