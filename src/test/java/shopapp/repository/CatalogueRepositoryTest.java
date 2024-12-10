package shopapp.repository;

import shopapp.model.Item;
import shopapp.exception.ItemNotFoundException;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class CatalogueRepositoryTest {
  @Test
  public void findByNameBasic() {
    CatalogueRepository catalogueRepository = new CatalogueRepository();

    Item item = catalogueRepository.findByName("JANINGE Chair");

    assertTrue(item.getId()==2);
    assertTrue(item.getColour().equals("white"));
  }

  @Test
  public void findByNameNoItem() {
    CatalogueRepository catalogueRepository = new CatalogueRepository();

    assertThrows(ItemNotFoundException.class, () -> catalogueRepository.findByName("chair"));
  }

  @Test
  public void findAll() {
    CatalogueRepository catalogueRepository = new CatalogueRepository();

    List<Item> items = catalogueRepository.findAll();
    assertTrue(items.get(0).getId()==1);
    assertTrue(items.get(1).getId()==2);
  }
}
