package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.model.Order.OrderStatus;

public class OrderTest {
  @Test
  public void createOrder() {
    Employee employee = new Employee(1, "Jan", "Kowalski", "jan.kowalski@example.com", "123456789");
    Order order = new Order(1, OrderStatus.NEW,  employee, new Delivery(1, Delivery.DeliveryType.COURIER, new Address(1, "Mleczna", "Warszawa", "02-123")));

    assertTrue(null != order);
    assertTrue(order.getId() == 1);
    assertTrue(order.getStatus() == OrderStatus.NEW);
    assertTrue(order.getEmployee().getId() == 1);
    assertTrue(order.getEmployee().getFirstName().equals("Jan"));
    assertTrue(order.getEmployee().getLastName().equals("Kowalski"));
    assertTrue(order.getEmployee().getEmail().equals("jan.kowalski@example.com"));
    assertTrue(order.getEmployee().getPhoneNumber().equals("123456789"));
    assertTrue(order.getDelivery().getId() == 1);
    assertTrue(order.getDelivery().getType() == Delivery.DeliveryType.COURIER);
    assertTrue(order.getDelivery().getAddress().getId() == 1);
    assertTrue(order.getDelivery().getAddress().getStreet().equals("Mleczna"));
    assertTrue(order.getDelivery().getAddress().getCity().equals("Warszawa"));
    assertTrue(order.getDelivery().getAddress().getZipCode().equals("02-123"));

  }
}
