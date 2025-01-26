package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.model.Address;
import shopapp.model.Client;
import shopapp.model.Delivery;
import shopapp.model.Employee;
import shopapp.model.Order;

import java.time.LocalDate;

public class OrderServiceTest {
  @Test
  public void getOrderByID() {
    OrderService orderService = new OrderService();
    Order order = orderService.getOrderByID(1);
    assertTrue(order.getEmployee().getFirstName().equals("Jan"));
  }

  @Test
  public void getOrderByIDNotFound() {
    OrderService orderService = new OrderService();
    Order order = orderService.getOrderByID(-1);
    assertTrue(order == null);
  }

  @Test
  public void createOrder() {
    EmployeeService employeeService = new EmployeeService();
    AddressService addressService = new AddressService();
    DeliveryService deliveryService = new DeliveryService();
    ClientService clientService = new ClientService();
    OrderService orderService = new OrderService();

    // Fetch employee with ID 1
    Employee employee = employeeService.authenticate("1", "1" );

    // Create delivery
    Address address = addressService.getAddressById(1);
    Delivery delivery = new Delivery(null, Delivery.DeliveryType.COURIER, address);
    deliveryService.create(delivery);

    // Create client
    Client client = new Client(null, "Andrzej", "Kowalski", "a.kowalski@example.com", "123456789");
    clientService.create(client);

    // Create order
    LocalDate today = LocalDate.now();
    Order newOrder = new Order(null, null, today, employee, delivery, client);
    orderService.create(newOrder);

    Order order = orderService.getOrderByID(newOrder.getId());
    assertEquals(order, newOrder);
  }
}
