package shopapp.repository;

import jakarta.persistence.EntityManager;
import shopapp.model.Delivery;

public class DeliveryRepository {
  public Delivery findById(Integer id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      return em.find(Delivery.class, id);
    } finally {
      em.close();
    }
  }
  public void create(Delivery delivery) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      em.getTransaction().begin();
      em.persist(delivery);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create delivery: " + delivery, e);
    } finally {
      em.close();
    }
  }
}
