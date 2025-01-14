package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.model.Address;
import shopapp.model.Delivery;
import shopapp.model.Employee;
import shopapp.model.Order;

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
    OrderService orderService = new OrderService();
    EmployeeService employeeService = new EmployeeService();
    DeliveryService deliveryService = new DeliveryService();
    AddressService addressService = new AddressService();

    Employee employee = employeeService.authenticate("1", "1" );

    Address address = addressService.getAddressById(1);
    Delivery delivery = deliveryService.create(new Delivery(null, Delivery.DeliveryType.COURIER, address));

    Order newOrder = new Order(null, null, employee, delivery);

    orderService.create(newOrder);

    Order order = orderService.getOrderByID(newOrder.getId());
    assertTrue(order.getId() == newOrder.getId());
    assertTrue(order.getEmployee().getFirstName().equals("Jan"));
  }
}
