package shopapp.repository;

import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceException;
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

  public WarehouseItem findById(int itemId, int warehouseId) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    WarehouseItem warehouseItem = null;

    try {
      CriteriaBuilder cb = em.getCriteriaBuilder();
      CriteriaQuery<WarehouseItem> query = cb.createQuery(WarehouseItem.class);
      Root<WarehouseItem> root = query.from(WarehouseItem.class);

      Predicate itemPredicate = cb.equal(root.get("item").get("id"), itemId);
      Predicate warehousePredicate = cb.equal(root.get("warehouse").get("id"), warehouseId);

      query.select(root).where(cb.and(itemPredicate, warehousePredicate));

      warehouseItem = em.createQuery(query).getResultList().stream().findFirst().orElse(null);
    }finally {
      em.close();
    }

    return warehouseItem;
  }

  public void addWarehouseItem(Item item, Warehouse warehouse, int amount) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    WarehouseItem warehouseItem = new WarehouseItem();
    warehouseItem.setItem(item);
    warehouseItem.setWarehouse(warehouse);
    warehouseItem.setQuantity(amount);

    try {
      em.getTransaction().begin();
      em.persist(warehouseItem);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to add this new item to warehouse: " + item, e);
    } finally {
      em.close();
    }
  }

  public void updateWarehouseItemQuantity(WarehouseItem warehouseItem, int amount) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    warehouseItem.setQuantity(warehouseItem.getQuantity() + amount);

    try {
      em.getTransaction().begin();
      em.merge(warehouseItem);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to update amount of this item: " + warehouseItem.getItem(), e);
    } finally {
      em.close();
    }
  }
}
