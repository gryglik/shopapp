package shopapp.service;

import jakarta.persistence.EntityManager;
import shopapp.model.Delivery;
import shopapp.repository.DatabaseManager;

public class DeliveryService {
  public Delivery create(Delivery delivery) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      em.getTransaction().begin();
      em.persist(delivery);
      em.getTransaction().commit();
      return delivery;
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create delivery: " + delivery, e);
    } finally {
      em.close();
    }
  }

  public Delivery findById(Integer id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      return em.find(Delivery.class, id);
    } finally {
      em.close();
    }
  }
}
