package shopapp.service;

import shopapp.repository.ItemRepository;
import shopapp.model.Item;
import java.util.List;

public class ItemService {
  private final ItemRepository catalogueRepository;

  public ItemService() {
    catalogueRepository = new ItemRepository();
  }

  public List<Item> getAllItems() {
    return catalogueRepository.findAll();
}
}