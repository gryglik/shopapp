package shopapp.service;

import java.util.List;

import shopapp.model.WarehouseItem;
import shopapp.repository.WarehouseItemRepository;

public class WarehouseItemService {
  private final WarehouseItemRepository wItemRepository;

  public WarehouseItemService() {
    wItemRepository = new WarehouseItemRepository();
  }

  public List<WarehouseItem> getAll(int warehouseId) {
    return wItemRepository.findAllFromWarehouse(warehouseId);
  }
}
