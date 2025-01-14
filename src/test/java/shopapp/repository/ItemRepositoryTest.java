package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import shopapp.model.Item;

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

    Item item = new Item(null,"table", 199f, "brown", 30, 40, 50, null);
    itemRepository.create(item);

    Optional<Item> titem = itemRepository.findAll()
            .stream()
            .filter(it -> "table".equals(it.getName()))
            .findFirst();

    assertTrue(titem.isPresent());
    assertEquals("table", titem.get().getName());
    assertEquals(199, titem.get().getPrice());
  }

  @Test
  public void findById() {
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.findById(1);

    assertEquals(1, item.getId());
    assertEquals(149, item.getPrice());
  }

  @Test
  public void complexSearchBasic() {
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.complexSearch("TEOdor");

    assertEquals("TEODORES Chair", item.getName());
  }

  @Test
  public void complexSearchNotFound() {
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.complexSearch("notfound");

    assertTrue(item == null);
  }
}
