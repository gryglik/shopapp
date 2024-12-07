package shopapp.repository;

import shopapp.exception.UserNotFoundException;
import shopapp.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class UserRepository {
  private final EntityManager entityManager;
  private final CriteriaBuilder criteriaBuilder;

  public UserRepository() {
    entityManager = DatabaseManager.getEmf().createEntityManager();
    criteriaBuilder = entityManager.getCriteriaBuilder();
  }

  public User findByUsername(String login) {
    CriteriaQuery<User> query = criteriaBuilder.createQuery(User.class);
    Root<User> root = query.from(User.class);

    query.select(root).where(criteriaBuilder.equal(root.get("login"), login));
    try {
      return entityManager.createQuery(query).getSingleResult();
    } catch (NoResultException e) {
      throw new UserNotFoundException("User with login: " + login + " not found.");
    }
  }
}
