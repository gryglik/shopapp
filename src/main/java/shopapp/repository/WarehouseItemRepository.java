package shopapp.repository;

import shopapp.model.*;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

public class WarehouseItemRepository {
  public List<WarehouseItem> findAll() {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<WarehouseItem> query = cb.createQuery(WarehouseItem.class);
    query.select(query.from(WarehouseItem.class));
    List<WarehouseItem> items = em.createQuery(query).getResultList();
    em.close();
    return items;
  }

  public void addById(int id, int amount) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();

      em.createQuery("UPDATE WarehouseItem p SET p.quantity = p.quantity + :amount WHERE p.id = :id")
              .setParameter("amount", amount)
              .setParameter("id", id)
              .executeUpdate();

      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
          em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to add given amount of item with id: " + id, e);
    } finally {
      em.close();
    }
  }
}
