package shopapp.repository;

import shopapp.model.EmployeeCredentials;
import shopapp.exception.EmployeeNotFoundException;

import jakarta.persistence.*;
import jakarta.persistence.criteria.*;

public class EmployeeCredentialsRepository {
  public EmployeeCredentials findByUsername(String username) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<EmployeeCredentials> query = cb.createQuery(EmployeeCredentials.class);
    Root<EmployeeCredentials> root = query.from(EmployeeCredentials.class);

    query.select(root).where(cb.equal(root.get("username"), username));
    EmployeeCredentials employeeCredentials = null;
    try {
      employeeCredentials = em.createQuery(query).getSingleResult();
    } catch (NoResultException e) {
      throw new EmployeeNotFoundException("Invalid userename");
    } finally {
      em.close();
    }
    return employeeCredentials;
  }
}
