package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import shopapp.model.Item;
import shopapp.model.Warehouse;
import shopapp.model.WarehouseItem;
import shopapp.service.WarehouseService;

public class WarehouseItemRepositoryTest {
  @Test
  public void findAllBasic()
  {
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    List<WarehouseItem> items = warehouseRepository.findAllFromWarehouse(1);

    assertTrue(items.size() > 0);
  }

  @Test
  public void findAllBasicForSecondWarehouse()
  {
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    List<WarehouseItem> items = warehouseRepository.findAllFromWarehouse(2);

    WarehouseItem wItem1 = items.get(0);
    WarehouseItem wItem2 = items.get(1);

    assertEquals(8, wItem1.getQuantity());
    assertEquals(7, wItem2.getQuantity());
  }

  @Test
  public void findById(){
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.findById(1);
    WarehouseService warehouseService = new WarehouseService();
    Warehouse warehouse = warehouseService.getWarehouseById(2);
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    WarehouseItem warehouseItem = warehouseRepository.findByItemAndWarehouse(item, warehouse);

    assertEquals(3, warehouseItem.getId());
    assertEquals(8, warehouseItem.getQuantity());
    assertEquals("TEODORES Chair", warehouseItem.getItem().getName());
  }

}
