package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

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

    Order order2 = orders.get(1);
    assertTrue(order2.getId() == 2);
    assertTrue(order2.getEmployee().getId() == 1);
    assertTrue(order2.getEmployee().getFirstName().equals("Jan"));
  }

  @Test
  public void createBasic() {
    OrderRepository orderRepository = new OrderRepository();
    EmployeeCredentialsRepository employeeCredentialsRepository = new EmployeeCredentialsRepository();
    DeliveryRepository deliveryRepository = new DeliveryRepository();
    AddressRepository addressRepository = new AddressRepository();

    Employee employee = employeeCredentialsRepository.findByUsername("1").getEmployee();

    Delivery delivery = new Delivery(null, Delivery.DeliveryType.COURIER, addressRepository.findById(1));
    deliveryRepository.create(delivery);

    Order order = new Order(null, null, employee, delivery);
    orderRepository.create(order);

    List<Order> orders = orderRepository.findAll();
    Order lastOrder = orders.get(orders.size() - 1);
    assertTrue(null != lastOrder.getId());
    assertTrue(lastOrder.getEmployee().getId() == 1);
  }

  @Test
  public void updateBasic() {
    OrderRepository orderRepository = new OrderRepository();
    EmployeeCredentialsRepository employeeCredentialsRepository = new EmployeeCredentialsRepository();

    Employee employee = employeeCredentialsRepository.findByUsername("1").getEmployee();
    Order order = new Order(null, null, employee, null);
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

    Employee employee = employeeCredentialsRepository.findByUsername("1").getEmployee();
    Order order = new Order(999, null, employee, null);

    assertThrows(Exception.class, () -> orderRepository.update(order));
  }
}