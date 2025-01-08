package shopapp.service;

import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.WarehouseItem;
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

    warehouseService.addById(1, 5, 1);

    items = warehouseRepository.findAllFromWarehouse(1);
    item = items.get(0);
    assertEquals(1, (int) item.getId());
    assertEquals(6, item.getQuantity());
  }

  @Test
  public void addByIdProductNotInWarehouse(){
    WarehouseItemRepository warehouseRepository = new WarehouseItemRepository();
    List<WarehouseItem> items = warehouseRepository.findAllFromWarehouse(1);

    assertNull(warehouseRepository.findById(3, 1));

    WarehouseItemService warehouseService = new WarehouseItemService();

    warehouseService.addById(3, 2, 1);

    WarehouseItem item = warehouseRepository.findById(3, 1);
    assertEquals(2, item.getQuantity());
    assertEquals(5, item.getId());
  }

  @Test
  public void addNegativeQuantityThrowsExceptionTest() {
    WarehouseItemService warehouseService = new WarehouseItemService();

    assertThrows(IllegalArgumentException.class, () -> {
      warehouseService.addById(1, -5, 1);
    });
  }
}
