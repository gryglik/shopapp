package shopapp.repository;

import jakarta.persistence.EntityManager;
import shopapp.model.Address;

public class AddressRepository {
  public Address findById(Integer id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      return em.find(Address.class, id);
    } finally {
      em.close();
    }
  }

  public void create(Address address) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      em.getTransaction().begin();
      em.persist(address);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create address: " + address, e);
    } finally {
      em.close();
    }
  }
}
