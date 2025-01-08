package shopapp.service;

import shopapp.repository.ItemRepository;
import shopapp.model.Item;
import java.util.List;

public class ItemService {
  private final ItemRepository itemRepository;

  public ItemService() {
    itemRepository = new ItemRepository();
  }

  public List<Item> getAllItems() {
    return itemRepository.findAll();
}
}