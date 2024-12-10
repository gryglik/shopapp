package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ItemTest
{

  @Test
  public void createItem() {
    Item item = new Item(1, "JANINGE Chair", "Dining Chair", 199, "white", 46, 50, 76, 0);

    assertTrue(item.getId()==1);
    assertTrue(item.getColour().equals("white"));
  }
}
