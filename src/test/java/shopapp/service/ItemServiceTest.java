package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Item;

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

    assertNull(item);
  }

  @Test
  public void testItemAlreadyExists() {
    ItemService itemService = new ItemService();
    Item item = new Item(null, "TEODORES Chair", 149f, "blue", 54, 46, 80, null);
    assertTrue(itemService.exists(item));
  }

  @Test
  public void testItemNotExists() {
    ItemService itemService = new ItemService();
    Item item = new Item(null, "TEODORES Chair", 149f, "green", 54, 46, 80, null);
    assertFalse(itemService.exists(item));
  }
}
