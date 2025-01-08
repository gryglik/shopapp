package shopapp.repository;

import jakarta.persistence.NoResultException;
import shopapp.model.Item;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

public class ItemRepository {

  public List<Item> findAll() {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<Item> query = cb.createQuery(Item.class);
    query.select(query.from(Item.class));

    List<Item> items = em.createQuery(query).getResultList();
    em.close();

    return items;
  }

  public void create(Item item) {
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

  public Item findById(int id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    Item item = null;
    try {
      item = em.find(Item.class, id);
    } finally {
      em.close();
    }
    return item;
  }

}
