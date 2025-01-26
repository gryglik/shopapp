package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Client;
import shopapp.model.Employee;
import shopapp.model.Order;
import shopapp.model.OrderItem;


public class OrderItemServiceTest {
  @Test
  public void getOrderItemsByOrderBasic() {
    EmployeeService employeeService = new EmployeeService();
    ClientService clientService = new ClientService();
    OrderService orderService = new OrderService();
    OrderItemService orderItemService = new OrderItemService();
    ItemService itemService = new ItemService();

    Employee employee = employeeService.authenticate("1", "1");

    Client client = new Client(null, "Andrzej", "Kowalski", "a.kowalski@example.com", "123456789");
    clientService.create(client);

    LocalDate today = LocalDate.now();
    Order order = new Order(null, null, today, employee, null, client);
    orderService.create(order);

    OrderItem item1 = new OrderItem(null, 2, itemService.getItemByID(1), order);
    OrderItem item2 = new OrderItem(null, 3, itemService.getItemByID(2), order);

    orderItemService.create(item1);
    orderItemService.create(item2);

    List<OrderItem> orderItems = orderItemService.getOrderItemsByOrder(order);
    assertEquals(orderItems.size(), 2);
  }

  @Test
  public void getTotalPriceBasic() {
    EmployeeService employeeService = new EmployeeService();
    ClientService clientService = new ClientService();
    OrderService orderService = new OrderService();
    OrderItemService orderItemService = new OrderItemService();
    ItemService itemService = new ItemService();

    Employee employee = employeeService.authenticate("1", "1");

    Client client = new Client(null, "Andrzej", "Kowalski", "a.kowalski@example.com", "123456789");
    clientService.create(client);

    LocalDate today = LocalDate.now();
    Order order = new Order(null, null, today, employee, null, client);
    orderService.create(order);

    OrderItem item1 = new OrderItem(null, 2, itemService.getItemByID(1), order);
    OrderItem item2 = new OrderItem(null, 3, itemService.getItemByID(2), order);

    orderItemService.create(item1);
    orderItemService.create(item2);

    Float totalPrice = orderItemService.getTotalPrice(order);
    assertEquals(totalPrice, 2 * itemService.getItemByID(1).getPrice() + 3 * itemService.getItemByID(2).getPrice());
  }
}