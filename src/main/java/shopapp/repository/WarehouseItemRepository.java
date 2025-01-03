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
}
