package shopapp.repository;

import shopapp.model.Item;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Predicate;

public class ItemRepository {

  public Item findById(int id) {
    try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
       return em.find(Item.class, id);
    }
  }

  public Item complexSearch(String searchString) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<Item> query = cb.createQuery(Item.class);
    Root<Item> root = query.from(Item.class);

    Predicate idPredicate = cb.equal(cb.toString(root.get("id")), searchString);
    Predicate namePredicate = cb.like(cb.lower(root.get("name")), "%" + searchString.toLowerCase() + "%");

    query.select(root).where(cb.or(idPredicate, namePredicate));

    Item item;
    try {
      item = em.createQuery(query).getSingleResult();
    } catch (Exception e) {
      item = null;
    } finally {
      em.close();
    }

    return item;
  }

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

}
