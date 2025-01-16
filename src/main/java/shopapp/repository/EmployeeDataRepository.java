package shopapp.repository;

import java.time.LocalDate;
import shopapp.model.EmployeeData;
import shopapp.model.Item;

import java.time.format.DateTimeFormatter;
import java.util.List;
import jakarta.persistence.criteria.Expression;

import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Predicate;

public class EmployeeDataRepository {
  public EmployeeData findByEmployeeId(Employee employee){
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<EmployeeData> query = cb.createQuery(EmployeeData.class);
    Root<EmployeeData> root = query.from(EmployeeData.class);

    // Predicate employeePredicate = cb.equal(root.get("employee_id"), employee);
    query.select(root).where(cb.equal(root.get("employee"), employee));

    EmployeeData item;
    try {
      item = em.createQuery(query).getSingleResult();
    } catch (Exception e) {
      item = null;
    } finally {
      em.close();
    }

    return item;
  }
}
