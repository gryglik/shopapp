package shopapp.repository;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lombok.Getter;

public class DatabaseManager {
  @Getter
  private static EntityManagerFactory emf;

  static {
    try {
      emf = Persistence.createEntityManagerFactory("memory database");
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException("Failed to initialise EntityManager");
    }
  }

  public static void close() {
    if (emf.isOpen()) {
      emf.close();
    }
  }
}
