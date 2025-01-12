package shopapp.repository;

import shopapp.model.AssignedTask;
import jakarta.persistence.EntityManager;

public class AssignedTaskRepository {
  public AssignedTask findByEmployeeIDAndDate(int id) {
    try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
       return em.find(AssignedTask.class, id);
    }
  }
}
