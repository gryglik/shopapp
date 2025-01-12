package shopapp.repository;

import shopapp.model.Employee;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Predicate;


public class EmployeeRepository {
  public Employee findById(int id) {
    try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
       return em.find(Employee.class, id);
    }
  }
}
