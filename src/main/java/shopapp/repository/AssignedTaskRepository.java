package shopapp.repository;

import java.time.LocalDate;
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


    // String desiredMonthYear = date.substring(0, 7);  // "yyyy/MM"

    Expression<Integer> monthExpression = cb.function("MONTH", Integer.class, root.get("dateStart"));
    Expression<Integer> yearExpression = cb.function("YEAR", Integer.class, root.get("dateStart"));

    Predicate monthPredicate = cb.equal(monthExpression, date.getMonthValue());
    Predicate yearPredicate = cb.equal(yearExpression, date.getYear());
    Predicate employeePredicate = cb.equal(root.get("employee"), employee);

    query.select(root).where(cb.and(monthPredicate, yearPredicate, employeePredicate));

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
