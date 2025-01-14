package shopapp.service;

import shopapp.model.Order;
import java.util.List;
import shopapp.repository.OrderRepository;

public class OrderService {
  private final OrderRepository orderRepository = new OrderRepository();

  public Order getOrderByID(Integer id) {
    return orderRepository.findById(id);
  }

  public void create(Order newOrder) {
    orderRepository.create(newOrder);
  }

  public void update(Order order) {
    orderRepository.update(order);
  }

  public List<Order> getAllOrders() {
    return orderRepository.findAll();
  }
}
