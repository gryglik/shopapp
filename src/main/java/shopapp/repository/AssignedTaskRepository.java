package shopapp.repository;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import shopapp.model.AssignedTask;
import shopapp.model.Employee;

public class AssignedTaskRepository {
  public List<AssignedTask> findByEmployeeIDAndDate(Employee employee, LocalDate date) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<AssignedTask> query = cb.createQuery(AssignedTask.class);
    Root<AssignedTask> root = query.from(AssignedTask.class);

    Predicate datePredicate = cb.equal(root.get("dateStart"), date);
    Predicate employeePredicate = cb.equal(root.get("employee"), employee);

    query.select(root).where(cb.and(datePredicate, employeePredicate));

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

  public List<AssignedTask> findByEmployeeIDAndMonth(Employee employee, LocalDate date) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<AssignedTask> query = cb.createQuery(AssignedTask.class);
    Root<AssignedTask> root = query.from(AssignedTask.class);

    Predicate dateGePredicate = cb.greaterThanOrEqualTo(root.get("dateStart"), LocalDate.of(date.getYear(), date.getMonthValue(), 1));
    Predicate dateLtPredicate = cb.lessThan(root.get("dateStart"), LocalDate.of(date.getYear(), date.getMonthValue(), 1).plusMonths(1));

    Predicate employeePredicate = cb.equal(root.get("employee"), employee);

    query.select(root).where(cb.and(dateGePredicate, dateLtPredicate, employeePredicate));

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

 public void create(AssignedTask assignedTask) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      em.getTransaction().begin();
      em.persist(assignedTask);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create assigned task: " + assignedTask, e);
    } finally {
      em.close();
    }
  }


}
