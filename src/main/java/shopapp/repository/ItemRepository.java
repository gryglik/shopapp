package shopapp.repository;

import shopapp.model.Item;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

public class ItemRepository {
  // public Item findByName(String name) {
  //   CriteriaQuery<Item> query = criteriaBuilder.createQuery(Item.class);
  //   Root<Item> root = query.from(Item.class);

  //   query.select(root).where(criteriaBuilder.equal(root.get("name"), name));
  //   try {
  //     return entityManager.createQuery(query).getSingleResult();
  //   } catch (NoResultException e) {
  //     throw new ItemNotFoundException("Item with name: " + name + " not found.");
  //   }
  // }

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
      //em.persist(item);
      em.merge(item);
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
