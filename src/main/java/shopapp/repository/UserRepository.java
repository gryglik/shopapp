package shopapp.repository;

import shopapp.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class UserRepository {
  private final EntityManager em;
  private final CriteriaBuilder cb;

  public UserRepository() {
    em = DatabaseManager.getEmf().createEntityManager();
    cb = em.getCriteriaBuilder();
  }

  public User findByUsername(String login) {
    CriteriaQuery<User> query = cb.createQuery(User.class);
    Root<User> root = query.from(User.class);

    query.select(root).where(cb.equal(root.get("login"), login));
    return em.createQuery(query).getSingleResult();
  }
}
