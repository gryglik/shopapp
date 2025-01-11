package shopapp.service;

import shopapp.model.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ItemServiceTest {
  @Test
  public void testGetAllItems() {
    ItemService itemService = new ItemService();
    List<Item> items = itemService.getAllItems();

    assertEquals("TEODORES Chair", items.get(0).getName());
  }

  @Test
  public void testGetItemByID() {
    ItemService itemService = new ItemService();
    Item item = itemService.getItemByID(1);

    assertEquals("TEODORES Chair", item.getName());
  }

  @Test
  public void testSearchItem() {
    ItemService itemService = new ItemService();
    Item item = itemService.getComplexSearch("TEOdor");

    assertEquals("TEODORES Chair", item.getName());
  }

  @Test
  public void testSearchItemNotFound() {
    ItemService itemService = new ItemService();
    Item item = itemService.getComplexSearch("notfound");

    assertEquals(null, item);
  }
}
