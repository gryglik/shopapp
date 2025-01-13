package shopapp.repository;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import shopapp.model.Order;
import shopapp.model.OrderItem;

public class OrderItemRepository {
  public List<OrderItem> findOrderItemsByOrder(Order order) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<OrderItem> query = cb.createQuery(OrderItem.class);
    Root<OrderItem> root = query.from(OrderItem.class);

    query.select(root).where(cb.equal(root.get("order"), order));

    List<OrderItem> orderItems = em.createQuery(query).getResultList();
    em.close();

    return orderItems;
  }

  public void create(OrderItem orderItem) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      em.getTransaction().begin();
      em.persist(orderItem);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create order item: " + orderItem, e);
    } finally {
      em.close();
    }
  }
}
