package shopapp.repository;

import jakarta.persistence.EntityManager;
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
