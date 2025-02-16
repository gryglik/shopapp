package shopapp.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import shopapp.model.Order;
import shopapp.model.OrderItem;

public class OrderRepository {

  public Order findById(Integer id) {
    try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
      return em.find(Order.class, id);
    }
  }

  public List<Order> findAll() {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<Order> query = cb.createQuery(Order.class);
    query.select(query.from(Order.class));

    List<Order> orders = em.createQuery(query).getResultList();
    em.close();

    return orders;
  }

  public Map<Order, Float> findAllOrdersWithPrice() {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      CriteriaBuilder cb = em.getCriteriaBuilder();
      CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
      Root<OrderItem> orderItemRoot = query.from(OrderItem.class);
      Join<OrderItem, Order> orderJoin = orderItemRoot.join("order");
      query.multiselect(
          orderJoin,
          cb.sum(cb.prod(orderItemRoot.get("quantity"), orderItemRoot.get("item").get("price")))
      );
      query.groupBy(orderJoin);
      List<Object[]> results = em.createQuery(query).getResultList();
      Map<Order, Float> ordersWithPrice = new HashMap<>();
      for (Object[] result : results) {
        ordersWithPrice.put((Order) result[0], ((Number) result[1]).floatValue());
      }
      return ordersWithPrice;
    } finally {
      em.close();
    }
  }

  public void create(Order order) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();
      em.persist(order);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create order: " + order, e);
    } finally {
      em.close();
    }
  }

  public void update(Order order) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();
      em.merge(order);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to update order: " + order, e);
    } finally {
      em.close();
    }
  }
}
