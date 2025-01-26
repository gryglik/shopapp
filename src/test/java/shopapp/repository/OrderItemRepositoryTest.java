package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Client;
import shopapp.model.Employee;
import shopapp.model.Order;
import shopapp.model.OrderItem;

public class OrderItemRepositoryTest {
  @Test
  public void createOrderItemBasic() {
    // Repositories
    EmployeeCredentialsRepository ec = new EmployeeCredentialsRepository();
    ClientRepository clientRepository = new ClientRepository();
    OrderRepository orderRepository = new OrderRepository();

    // Creating order
    Employee employee = ec.findByUsername("1").getEmployee();

    Client client = new Client(null, "Adam", "Nowak", "a.nowak@example.com", "987654321");
    clientRepository.create(client);

    LocalDate date = LocalDate.of(2025, 1, 14);
    Order order = new Order(null, null, date, employee, null, client);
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
