package shopapp.service;

import shopapp.model.Item;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
    Item item = new Item(null, "TEODORES Chair", 149f, "blue", 54, 46, 80, "teodores_blue.jpeg");
    assertTrue(itemService.exists(item));
  }

  @Test
  public void testItemNotExists() {
    ItemService itemService = new ItemService();
    Item item = new Item(null, "TEODORES Chair", 149f, "green", 54, 46, 80, "teodores_blue.jpeg");
    assertFalse(itemService.exists(item));
  }
}
