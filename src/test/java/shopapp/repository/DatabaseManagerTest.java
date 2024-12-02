package shopapp.repository;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import jakarta.persistence.EntityManagerFactory;

public class DatabaseManagerTest
{
  @Test
  public void testDatabaseConnection()
  {
    EntityManagerFactory em = DatabaseManager.getEmf();
    assertTrue(em.isOpen());
    DatabaseManager.close();
  }
}
