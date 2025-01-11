package shopapp.service;

import shopapp.model.Employee;
import shopapp.model.Order;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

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

    Employee employee = employeeService.authenticate("user1", "pass1" );
    Order newOrder = new Order(null, employee);

    orderService.create(newOrder);

    Order order = orderService.getOrderByID(newOrder.getId());
    assertTrue(order.getId() == newOrder.getId());
    assertTrue(order.getEmployee().getFirstName().equals("Jan"));
  }
}
