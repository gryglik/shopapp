package shopapp.service;

import shopapp.repository.ItemRepository;
import shopapp.model.Item;
import java.util.List;

public class ItemService {
  private final ItemRepository itemRepository;

  public ItemService() {
    itemRepository = new ItemRepository();
  }

  public Item getItemByID(Integer id) {
    return itemRepository.findById(id);
  }

  public List<Item> getAllItems() {
    return itemRepository.findAll();
  }

  public Item getComplexSearch(String name) {
    return itemRepository.complexSearch(name);
  }
}