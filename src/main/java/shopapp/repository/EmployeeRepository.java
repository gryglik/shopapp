package shopapp.repository;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import shopapp.model.Employee;


public class EmployeeRepository {

  public Employee findById(int id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      return em.find(Employee.class, id);
    } finally {
      em.close();
    }
  }

  public List<Employee> findAll(){
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();
    CriteriaQuery<Employee> query = cb.createQuery(Employee.class);
    query.select(query.from(Employee.class));
    List<Employee> employees = em.createQuery(query).getResultList();
    em.close();
    return employees;
  }

  public void update(Employee employee) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    try {
      em.getTransaction().begin();
      em.merge(employee);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to update employee: " + employee, e);
    } finally {
      em.close();
    }
  }
}
