package shopapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionTest {
  @Test
  public void createPosition() {
    Position position = new Position(1, "Sprzedawca", 6000, 7000);
    assertEquals("Sprzedawca", position.getName());
    assertEquals(6000, position.getMinSalary());
    assertEquals(7000, position.getMaxSalary());
  }
}
