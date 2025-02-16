package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

import shopapp.model.Order.OrderStatus;

import java.time.LocalDate;

public class OrderTest {
  @Test
  public void createOrder() {
    Position position = new Position(1, "Sprzedawca", 6000, 7000);
    Address address = new Address(1, "Mleczna", "Warszawa", "00-001");
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789", 7000, address, position);
    Client client = new Client(1, "Adam", "Nowak", "a.nowak@example.com", "987654321");
    LocalDate date = LocalDate.of(2025, 1, 14);
    Order order = new Order(1, OrderStatus.NEW, date, employee, null, client);

    assertNotNull(order);
    assertEquals(1, (int) order.getId());
    assertSame(OrderStatus.NEW, order.getStatus());
    assertEquals(1, (int) order.getEmployee().getId());
    assertEquals("Jan", order.getEmployee().getFirstName());
    assertEquals("Kowalski", order.getEmployee().getLastName());
    assertEquals("jan.kowalski@example.com", order.getEmployee().getEmail());
    assertEquals("123456789", order.getEmployee().getPhoneNumber());
    assertEquals(order.getEmployee().getPosition(), position);
    assertEquals(1, order.getClient().getId());
    assertEquals("Adam", order.getClient().getFirstName());
    assertEquals("Nowak", order.getClient().getLastName());
    assertEquals("a.nowak@example.com", order.getClient().getEmail());
    assertEquals("987654321", order.getClient().getPhoneNumber());
    assertEquals("2025-01-14", order.getDate().toString());
  }
}
