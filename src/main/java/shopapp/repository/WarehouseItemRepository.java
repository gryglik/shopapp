package shopapp.repository;

import jakarta.persistence.criteria.Predicate;
import shopapp.model.*;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class WarehouseItemRepository {
  public List<WarehouseItem> findAllFromWarehouse(int warehouse_id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<WarehouseItem> query = cb.createQuery(WarehouseItem.class);

    Root<WarehouseItem> root = query.from(WarehouseItem.class);
    query.select(root).where(cb.equal(root.get("warehouse").get("id"), warehouse_id));

    List<WarehouseItem> items = em.createQuery(query).getResultList();

    em.close();
    return items;
  }

  public WarehouseItem findByItemAndWarehouse(Item item, Warehouse warehouse) {
    try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
      CriteriaBuilder cb = em.getCriteriaBuilder();
      CriteriaQuery<WarehouseItem> query = cb.createQuery(WarehouseItem.class);
      Root<WarehouseItem> root = query.from(WarehouseItem.class);

      Predicate itemPredicate = cb.equal(root.get("item"), item);
      Predicate warehousePredicate = cb.equal(root.get("warehouse"), warehouse);

      query.select(root).where(cb.and(itemPredicate, warehousePredicate));

      return em.createQuery(query).getResultList().stream().findFirst().orElse(null);
    }
  }

  public void create(WarehouseItem item) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();
      em.persist(item);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create item: " + item, e);
    } finally {
      em.close();
    }
  }

  public void update(WarehouseItem item) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();
      em.merge(item);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to update order: " + item, e);
    } finally {
      em.close();
    }
  }

  public void delete(WarehouseItem item) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
        em.getTransaction().begin();
        WarehouseItem managedItem = em.merge(item);
        em.remove(managedItem);
        em.getTransaction().commit();
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        throw new RuntimeException("Failed to delete item: " + item, e);
    } finally {
        em.close();
    }
}

}
