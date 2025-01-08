package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.WarehouseItem;

public class WarehouseItemServiceTest {
  @Test
  public void testGetAll() {
    WarehouseItemService warehouseItemService = new WarehouseItemService();

    List<WarehouseItem> items = warehouseItemService.getAll(1);

    WarehouseItem wItem = items.get(0);
    assertTrue(wItem.getId() == 1);
    assertTrue(wItem.getItem().getName().equals("TEODORES Chair"));
  }
}
