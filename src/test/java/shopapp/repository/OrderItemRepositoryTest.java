package shopapp.repository;

import shopapp.model.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

public class OrderItemRepositoryTest {
  @Test
  public void createOrderItemBasic() {
    // Accessing employee
    EmployeeCredentialsRepository ec = new EmployeeCredentialsRepository();
    Employee employee = ec.findByUsername("1").getEmployee();

    // Creating order
    Order order = new Order(null, null, employee);
    OrderRepository orderRepository = new OrderRepository();
    orderRepository.create(order);

    // Creating order items
    ItemRepository itemRepository = new ItemRepository();
    OrderItemRepository orderItemRepository = new OrderItemRepository();

    OrderItem item1 = new OrderItem(null, 3, itemRepository.findAll().get(0), order);
    orderItemRepository.create(item1);

    OrderItem item2 = new OrderItem(null, 5, itemRepository.findAll().get(1), order);
    orderItemRepository.create(item2);

    // Accessing items
    List<OrderItem> orderItems = orderItemRepository.findOrderItemsByOrder(order);
    assertTrue(orderItems.get(0).getQuantity() == 3);
    assertTrue(orderItems.get(0).getOrder().getEmployee().getFirstName().equals("Jan"));
  }
}
