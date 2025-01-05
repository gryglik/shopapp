package shopapp.repository;

import shopapp.model.Item;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ItemRepositoryTest {

  @Test
  public void findAll() {
    ItemRepository itemRepository = new ItemRepository();

    List<Item> items = itemRepository.findAll();
    assertTrue(items.get(0).getId()==1);
    assertTrue(items.get(1).getId()==2);
  }

  @Test
  public void create() {
    ItemRepository itemRepository = new ItemRepository();

    Item item = new Item(null,"table", 199, "brown", 30, 40, 50);
    itemRepository.create(item);

    assertTrue(itemRepository.findAll()
                             .stream()
                             .filter(it -> it.getId() == 3)
                             .findFirst()
                             .isPresent());
  }
}
