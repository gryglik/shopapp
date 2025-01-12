package shopapp.repository;

import java.util.List;

import shopapp.model.AssignedTask;
import shopapp.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Predicate;

public class AssignedTaskRepository {
  public List<AssignedTask> findByEmployeeIDAndDate(Employee employee, String date) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<AssignedTask> query = cb.createQuery(AssignedTask.class);
    Root<AssignedTask> root = query.from(AssignedTask.class);

    Predicate datePredicate = cb.equal(cb.toString(root.get("dateStart")), date);
    Predicate employeePredicate = cb.equal(root.get("employee"), employee);

    query.select(root).where(cb.and(datePredicate, employeePredicate));
    // query.select(root).where(cb.equal(root.get("order"), order));

    List<AssignedTask> assignedTask;
    try {
      assignedTask = em.createQuery(query).getResultList();
    } catch (Exception e) {
      assignedTask = null;
    } finally {
      em.close();
    }

    return assignedTask;
  }
}
