package shopapp.repository;

import java.io.FileInputStream;
import java.util.Properties;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lombok.Getter;

public class DatabaseManager {
  @Getter
  private static EntityManagerFactory emf;
  private static final Properties properties = new Properties();

  static {
    try (FileInputStream fis = new FileInputStream("config.properties")) {
      properties.load(fis);
    } catch (Exception e) {
      throw new RuntimeException("Failed to load properties file");
    }

    try {
      emf = Persistence.createEntityManagerFactory(properties.getProperty("db.mode"));
    } catch (Exception e) {
      throw new RuntimeException("Failed to initialise EntityManager");
    }
  }
}
