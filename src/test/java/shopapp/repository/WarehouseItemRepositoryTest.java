package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import shopapp.model.Item;
import org.junit.jupiter.api.Test;

import shopapp.model.WarehouseItem;
import shopapp.service.WarehouseItemService;

public class WarehouseItemRepositoryTest {
  @Test
  public void findAllBasic()
  {
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    List<WarehouseItem> items = warehouseRepository.findAllFromWarehouse(1);

    WarehouseItem wItem1 = items.get(0);
    WarehouseItem wItem2 = items.get(1);

    assertEquals(1, (int) wItem1.getId());
    assertEquals(1, wItem1.getQuantity());

    assertEquals(2, (int) wItem2.getId());
    assertEquals(2, wItem2.getQuantity());

    Item item1 = wItem1.getItem();
    assertEquals(1, (int) item1.getId());
    assertEquals("TEODORES Chair", item1.getName());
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
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    WarehouseItem warehouseItem = warehouseRepository.findById(1, 2);

    assertEquals(3, warehouseItem.getId());
    assertEquals(8, warehouseItem.getQuantity());
    assertEquals("TEODORES Chair", warehouseItem.getItem().getName());
  }

}
