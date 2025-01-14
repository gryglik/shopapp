package shopapp.repository;

import shopapp.model.Task;
import java.util.List;

import jakarta.persistence.*;
import jakarta.persistence.criteria.*;

public class TaskRepository {

  public List<Task> getAllTasks() {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    CriteriaQuery<Task> query = cb.createQuery(Task.class);
    Root<Task> root = query.from(Task.class);

    query.select(root);

    List<Task> tasks;
    try {
      tasks = em.createQuery(query).getResultList();
    } catch (Exception e) {
      tasks = null;
    } finally {
      em.close();
    }
    em.close();

    return tasks;
  }

}
