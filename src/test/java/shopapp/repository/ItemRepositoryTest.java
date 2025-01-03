package shopapp.repository;

import shopapp.model.Item;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ItemRepositoryTest {
  // @Test
  // public void findByNameBasic() {
  //   ItemRepository itemRepository = new ItemRepository();

  //   Item item = itemRepository.findByName("JANINGE Chair");

  //   assertTrue(item.getId()==2);
  //   assertTrue(item.getColour().equals("white"));
  // }

  // @Test
  // public void findByNameNoItem() {
  //   ItemRepository itemRepository = new ItemRepository();

  //   assertThrows(ItemNotFoundException.class, () -> itemRepository.findByName("chair"));
  // }

  @Test
  public void findAll() {
    ItemRepository itemRepository = new ItemRepository();

    List<Item> items = itemRepository.findAll();
    assertTrue(items.get(0).getId()==1);
    assertTrue(items.get(1).getId()==2);
  }
}
