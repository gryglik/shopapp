package shopapp.repository;

import shopapp.exception.EmployeeNotFoundException;
import shopapp.model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class EmployeeRepository {
  public Employee findByLogin(String login) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<Employee> query = cb.createQuery(Employee.class);
    Root<Employee> root = query.from(Employee.class);

    query.select(root).where(cb.equal(root.get("login"), login));
    Employee employee = null;
    try {
      employee = em.createQuery(query).getSingleResult();
    } catch (NoResultException e) {
      throw new EmployeeNotFoundException("Invalid login");
    } finally {
      em.close();
    }

    return employee;
  }
}
