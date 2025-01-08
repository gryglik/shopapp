package shopapp.service;

import shopapp.model.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ItemServiceTest {
  @Test
  public void testGetAllItems() {
    ItemService itemService = new ItemService();
    List<Item> items = itemService.getAllItems();

    assertEquals("TEODORES Chair", items.get(0).getName());
  }
}
