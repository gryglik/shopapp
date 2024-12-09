package shopapp.repository;

import shopapp.exception.EmployeeNotFoundException;
import shopapp.model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class EmployeeRepository {
  private final EntityManager entityManager;
  private final CriteriaBuilder criteriaBuilder;

  public EmployeeRepository() {
    entityManager = DatabaseManager.getEmf().createEntityManager();
    criteriaBuilder = entityManager.getCriteriaBuilder();
  }

  public Employee findByLogin(String login) {
    CriteriaQuery<Employee> query = criteriaBuilder.createQuery(Employee.class);
    Root<Employee> root = query.from(Employee.class);

    query.select(root).where(criteriaBuilder.equal(root.get("login"), login));
    try {
      return entityManager.createQuery(query).getSingleResult();
    } catch (NoResultException e) {
      //throw new EmployeeNotFoundException("Employee with login: " + login + " not found.");
      throw new EmployeeNotFoundException("Invalid login");
    }
  }
}
