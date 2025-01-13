package shopapp.service;

import java.util.List;

import shopapp.model.Order;
import shopapp.model.OrderItem;
import shopapp.repository.OrderItemRepository;

public class OrderItemService {
  final OrderItemRepository orderItemRepository = new OrderItemRepository();

  public void create(OrderItem orderItem) {
    orderItemRepository.create(orderItem);
  }

  public List<OrderItem> getOrderItemsByOrder(Order order) {
    return orderItemRepository.findOrderItemsByOrder(order);
  }

  public Float getTotalPrice(Order order) {
    List<OrderItem> orderItems = getOrderItemsByOrder(order);
    return orderItems.stream()
                     .map(OrderItem::getTotal)
                     .reduce(0.0f, Float::sum);
  }
}
