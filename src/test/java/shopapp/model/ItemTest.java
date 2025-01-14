package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ItemTest
{

  @Test
  public void createItem() {
    Item item = new Item(1, "chair", 199f, "blue", 60, 70, 150, null);

    assertTrue(item.getId() ==1 );
    assertTrue(item.getName().equals("chair"));
    assertTrue(item.getPrice() == 199);
    assertTrue(item.getColour().equals("blue"));
    assertTrue(item.getLength() == 60);
    assertTrue(item.getWidth() == 70);
    assertTrue(item.getHeight() == 150);
  }
}
