package shopapp.service;

import shopapp.model.Order;

import shopapp.repository.OrderRepository;

public class OrderService {
  private final OrderRepository orderRepository = new OrderRepository();

  public Order getOrderByID(Integer id) {
    return orderRepository.findById(id);
  }

  public void create(Order newOrder) {
    try {
      orderRepository.create(newOrder);
    } catch (Exception e) {
      throw new RuntimeException("Failed to create order ", e);
    }
  }
}
