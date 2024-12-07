package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManagerFactory;


public class DatabaseManagerTest
{
  @Test
  public void testDatabaseConnection()
  {
    EntityManagerFactory em = DatabaseManager.getEmf();
    assertTrue(em.isOpen());
  }
}
