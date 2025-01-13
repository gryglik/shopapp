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
  public List<AssignedTask> findByEmployeeIDAndDate(Employee employee, String date) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<AssignedTask> query = cb.createQuery(AssignedTask.class);
    Root<AssignedTask> root = query.from(AssignedTask.class);

    Predicate datePredicate = cb.equal(cb.toString(root.get("dateStart")), date);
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

  public List<AssignedTask> findByEmployeeIDAndMonth(Employee employee, String date) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<AssignedTask> query = cb.createQuery(AssignedTask.class);
    Root<AssignedTask> root = query.from(AssignedTask.class);

    // Parsowanie daty wejściowej do LocalDate
    // LocalDate dateMonth = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    // int month = dateMonth.getMonthValue();
    // int year = dateMonth.getYear();

    // // Formatowanie daty wejściowej do "yyyy/MM"
    // String desiredMonthYear = String.format("%04d/%02d", year, month);
    String desiredMonthYear = date.substring(0, 7);  // "yyyy/MM"

    // Używanie substring do wyciągnięcia "yyyy/MM" z daty w bazie
    Expression<String> dateSubstring = cb.substring(root.get("dateStart"), 1, 7);  // "yyyy/MM" - od 1 do 7 znaków
    Predicate monthYearPredicate = cb.equal(dateSubstring, desiredMonthYear);
    Predicate employeePredicate = cb.equal(root.get("employee"), employee);

    query.select(root).where(cb.and(monthYearPredicate, employeePredicate));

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
