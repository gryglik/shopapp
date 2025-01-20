package shopapp.service;

import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Item;
import shopapp.model.Warehouse;
import shopapp.model.WarehouseItem;
import shopapp.repository.ItemRepository;
import shopapp.repository.WarehouseItemRepository;

import static org.junit.jupiter.api.Assertions.*;

public class WarehouseItemServiceTest {
  @Test
  public void testGetAll() {
    WarehouseItemService warehouseItemService = new WarehouseItemService();

    List<WarehouseItem> items = warehouseItemService.getAll(1);

    WarehouseItem wItem = items.get(0);
    assertEquals(1, (int) wItem.getId());
    assertEquals("TEODORES Chair", wItem.getItem().getName());
  }

  @Test
  public void addByIdBasic(){
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    List<WarehouseItem> items = warehouseRepository.findAllFromWarehouse(1);

    WarehouseItem item = items.get(0);

    assertEquals(1, (int) item.getId());
    assertEquals(1, item.getQuantity());

    WarehouseItemService warehouseService = new WarehouseItemService();
    ItemService itemService = new ItemService();
    Item item2 = itemService.getItemByID(1);

    warehouseService.addById(item2, 5, 1);

    items = warehouseRepository.findAllFromWarehouse(1);
    item = items.get(0);
    assertEquals(1, (int) item.getId());
    assertEquals(6, item.getQuantity());
  }

  @Test
  public void addByIdProductNotInWarehouse(){
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.findById(3);
    WarehouseService warehouseService = new WarehouseService();
    Warehouse warehouse = warehouseService.getWarehouseById(2);
    WarehouseItemRepository warehouseItemRepository = new WarehouseItemRepository();
    assertNull(warehouseItemRepository.findByItemAndWarehouse(item, warehouse));

    WarehouseItemService warehouseItemService = new WarehouseItemService();
    warehouseItemService.addById(item, 2, 2);

    WarehouseItem wItem = warehouseItemRepository.findByItemAndWarehouse(item, warehouse);
    assertEquals(2, wItem.getQuantity());
    assertEquals(5, wItem.getId());
  }

  @Test
  public void addNegativeQuantityThrowsExceptionTest() {
    WarehouseItemService warehouseService = new WarehouseItemService();
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.findById(3);
    assertThrows(IllegalArgumentException.class, () ->
            warehouseService.addById(item, -5, 1));
  }
}
