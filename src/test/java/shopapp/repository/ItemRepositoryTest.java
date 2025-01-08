package shopapp.repository;

import shopapp.model.Item;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ItemRepositoryTest {

  @Test
  public void findAll() {
    ItemRepository itemRepository = new ItemRepository();

    List<Item> items = itemRepository.findAll();
    assertEquals(1, (int) items.get(0).getId());
    assertEquals(2, (int) items.get(1).getId());
  }

  @Test
  public void create() {
    ItemRepository itemRepository = new ItemRepository();

    Item item = new Item(null,"table", 199, "brown", 30, 40, 50);
    itemRepository.create(item);

    Optional<Item> titem = itemRepository.findAll()
            .stream()
            .filter(it -> "table".equals(it.getName()))
            .findFirst();

    assertTrue(titem.isPresent());
    assertEquals("table", titem.get().getName());
    assertEquals(199, titem.get().getPrice());

    assertTrue(itemRepository.findAll()
                             .stream()
                             .anyMatch(it -> it.getId() == 3));
  }

  @Test
  public void findById() {
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.findById(1);

    assertEquals(1, item.getId());
    assertEquals(149, item.getPrice());
  }
}
