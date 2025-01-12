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

  // public Employee findByNames(String firstName, String lastName) {
  //   try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
  //     CriteriaBuilder cb = em.getCriteriaBuilder();
  //     CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
  //     Root<Employee> root = cq.from(Employee.class);

  //     Predicate firstNamePredicate = cb.equal(root.get("firstName"), firstName);
  //     Predicate lastNamePredicate = cb.equal(root.get("lastName"), lastName);

  //     cq.where(cb.and(firstNamePredicate, lastNamePredicate));

  //     return em.createQuery(cq).getSingleResult();
  //   }
  // }
}
