package shopapp.service;

import shopapp.model.OrderItem;
import shopapp.model.Order;
import shopapp.repository.OrderItemRepository;
import java.util.List;

public class OrderItemService {
  final OrderItemRepository orderItemRepository = new OrderItemRepository();

  public void create(OrderItem orderItem) {
    orderItemRepository.create(orderItem);
  }

  public List<OrderItem> getOrderItemsByOrder(Order order) {
    return orderItemRepository.findOrderItemsByOrder(order);
  }
}
