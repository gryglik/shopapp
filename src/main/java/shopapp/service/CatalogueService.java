package shopapp.service;

import shopapp.repository.CatalogueRepository;
import shopapp.model.Item;
import java.util.List;

public class CatalogueService {
  private final CatalogueRepository catalogueRepository;

  public CatalogueService() {
    catalogueRepository = new CatalogueRepository();
  }

  public List<Item> getAllItems() {
    return catalogueRepository.findAll();
}
}