package shopapp.repository;

import shopapp.model.Item;
import shopapp.exception.ItemNotFoundException;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class CatalogueRepository {
  private final EntityManager entityManager;
  private final CriteriaBuilder criteriaBuilder;

  public CatalogueRepository() {
    entityManager = DatabaseManager.getEmf().createEntityManager();
    criteriaBuilder = entityManager.getCriteriaBuilder();
  }

  public Item findByName(String name) {
    CriteriaQuery<Item> query = criteriaBuilder.createQuery(Item.class);
    Root<Item> root = query.from(Item.class);

    query.select(root).where(criteriaBuilder.equal(root.get("name"), name));
    try {
      return entityManager.createQuery(query).getSingleResult();
    } catch (NoResultException e) {
      throw new ItemNotFoundException("Item with name: " + name + " not found.");
    }
  }

  public List<Item> findAll() {
    CriteriaQuery<Item> query = criteriaBuilder.createQuery(Item.class);
    query.select(query.from(Item.class));
    return entityManager.createQuery(query).getResultList();
  }
}
