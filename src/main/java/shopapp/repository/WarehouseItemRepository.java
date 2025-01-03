package shopapp.repository;

import shopapp.model.*;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

public class WarehouseItemRepository {
  private final EntityManager entityManager;
  private final CriteriaBuilder criteriaBuilder;

  public WarehouseItemRepository() {
    entityManager = DatabaseManager.getEmf().createEntityManager();
    criteriaBuilder = entityManager.getCriteriaBuilder();
  }

  public List<WarehouseItem> findAll() {
    CriteriaQuery<WarehouseItem> query = criteriaBuilder.createQuery(WarehouseItem.class);
    return entityManager.createQuery(query
      .select(query
      .from(WarehouseItem.class)))
      .getResultList();
  }
}
