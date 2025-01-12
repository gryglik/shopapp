package shopapp.repository;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import shopapp.model.Order;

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
