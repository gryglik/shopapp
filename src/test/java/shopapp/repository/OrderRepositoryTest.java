package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Client;
import shopapp.model.Delivery;
import shopapp.model.Employee;
import shopapp.model.Order;

public class OrderRepositoryTest {

  @Test
  public void findByIdBasic() {
    OrderRepository orderRepository = new OrderRepository();

    Order order = orderRepository.findById(1);

    assertTrue(order.getId() == 1);
    assertTrue(order.getEmployee().getId() == 1);
    assertTrue(order.getEmployee().getFirstName().equals("Jan"));
  }

  @Test
  public void findByIdNotFound() {
    OrderRepository orderRepository = new OrderRepository();

    assertTrue(null == orderRepository.findById(-1));
  }

  @Test
  public void findAllBasic() {
    OrderRepository orderRepository = new OrderRepository();

    List<Order> orders = orderRepository.findAll();

    Order order1 = orders.get(0);
    assertTrue(order1.getId() == 1);
    assertTrue(order1.getEmployee().getId() == 1);
    assertTrue(order1.getEmployee().getFirstName().equals("Jan"));
    assertEquals(order1.getClient().getFirstName(), "Adam");

    Order order2 = orders.get(1);
    assertTrue(order2.getId() == 2);
    assertTrue(order2.getEmployee().getId() == 1);
    assertTrue(order2.getEmployee().getFirstName().equals("Jan"));
    assertEquals(order2.getClient().getFirstName(), "Barbara");

  }

  @Test
  public void createBasic() {
    OrderRepository orderRepository = new OrderRepository();
    EmployeeCredentialsRepository employeeCredentialsRepository = new EmployeeCredentialsRepository();
    DeliveryRepository deliveryRepository = new DeliveryRepository();
    AddressRepository addressRepository = new AddressRepository();
    ClientRepository clientRepository = new ClientRepository();

    Employee employee = employeeCredentialsRepository.findByUsername("1").getEmployee();

    Delivery delivery = new Delivery(null, Delivery.DeliveryType.COURIER, addressRepository.findById(1));
    deliveryRepository.create(delivery);

    Client client = new Client(null, "Wojciech", "Kowalski", "w.kowalski@example.com", "123456789");
    clientRepository.create(client);
    LocalDate date = LocalDate.of(2025, 1, 14);
    Order order = new Order(null, null, date, employee, delivery, client);
    orderRepository.create(order);

    List<Order> orders = orderRepository.findAll();
    Order lastOrder = orders.get(orders.size() - 1);
    assertTrue(null != lastOrder.getId());
    assertTrue(lastOrder.getEmployee().getId() == 1);
    assertTrue(lastOrder.getClient().getFirstName().equals("Wojciech"));
  }

  @Test
  public void updateBasic() {
    OrderRepository orderRepository = new OrderRepository();
    EmployeeCredentialsRepository employeeCredentialsRepository = new EmployeeCredentialsRepository();
    ClientRepository clientRepository = new ClientRepository();

    Employee employee = employeeCredentialsRepository.findByUsername("1").getEmployee();

    Client client = new Client(null, "Albert", "Kosa", "a.kosa@example.com", "987654321");
    clientRepository.create(client);

    LocalDate date = LocalDate.of(2025, 1, 14);
    Order order = new Order(null, null, date, employee, null, client);
    orderRepository.create(order);

    order.setStatus(Order.OrderStatus.PROCESSING);
    orderRepository.update(order);

    Order updatedOrder = orderRepository.findById(order.getId());

    assertTrue(updatedOrder.getStatus() == Order.OrderStatus.PROCESSING);
  }

  @Test
  public void updateNonExistentOrder() {
    OrderRepository orderRepository = new OrderRepository();
    EmployeeCredentialsRepository employeeCredentialsRepository = new EmployeeCredentialsRepository();
    ClientRepository clientRepository = new ClientRepository();

    Employee employee = employeeCredentialsRepository.findByUsername("1").getEmployee();

    Client client = new Client(null, "Albert", "Kosa", "a.kosa@example.com", "987654321");
    clientRepository.create(client);

    LocalDate date = LocalDate.of(2025, 1, 14);
    Order order = new Order(999, null, date, employee, null, client);

    assertThrows(Exception.class, () -> orderRepository.update(order));
  }
}