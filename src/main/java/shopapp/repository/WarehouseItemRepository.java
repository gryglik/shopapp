package shopapp.repository;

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

  public void addById(int id, int amount, int warehouseId) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();

      em.createQuery("UPDATE WarehouseItem p SET p.quantity = p.quantity + :amount WHERE p.id = :id AND p.warehouse.id = :warehouse_id")
              .setParameter("amount", amount)
              .setParameter("id", id)
              .setParameter("warehouse_id", warehouseId)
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
