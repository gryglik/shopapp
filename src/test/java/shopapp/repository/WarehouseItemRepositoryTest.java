package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import shopapp.model.Item;
import org.junit.jupiter.api.Test;

import shopapp.model.WarehouseItem;

public class WarehouseItemRepositoryTest {
  @Test
  public void findAllBasic()
  {
    WarehouseItemRepository warehouse = new WarehouseItemRepository();
    List<WarehouseItem> items = warehouse.findAll();

    WarehouseItem wItem1 = items.get(0);
    WarehouseItem wItem2 = items.get(1);

    assertTrue(wItem1.getId() == 1);
    assertTrue(wItem1.getQuantity() == 1);

    assertTrue(wItem2.getId() == 2);
    assertTrue(wItem2.getQuantity() == 2);

    Item item1 = wItem1.getItem();
    assertTrue(item1.getId() == 1);
    assertTrue(item1.getName().equals("TEODORES Chair"));
  }
}
