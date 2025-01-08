package shopapp.service;

import java.util.List;

import shopapp.model.Item;
import shopapp.model.Warehouse;
import shopapp.model.WarehouseItem;
import shopapp.repository.ItemRepository;
import shopapp.repository.WarehouseItemRepository;
import shopapp.repository.WarehouseRepository;

public class WarehouseItemService {
  private final WarehouseItemRepository wItemRepository;

  public WarehouseItemService() {
    wItemRepository = new WarehouseItemRepository();
  }

  public List<WarehouseItem> getAll(int warehouseId) {
    return wItemRepository.findAllFromWarehouse(warehouseId);
  }

  public void addById(int itemId, int amount, int warehouseId) {
    if (amount < 0) {
      throw new IllegalArgumentException("Nie można dodać ujemnej liczby przedmiotów do magazynu.");
    }
    ItemRepository itemRepository = new ItemRepository();
    Item item = itemRepository.findById(itemId);

    if (item == null) throw new IllegalArgumentException("Produkt o ID " + itemId + " nie istnieje.");

    WarehouseItem warehouseItem = wItemRepository.findById(itemId, warehouseId);

    if (warehouseItem == null) {
      WarehouseService warehouseService = new WarehouseService();
      Warehouse warehouse = warehouseService.getWarehouseById(warehouseId);
      wItemRepository.addWarehouseItem(item, warehouse, amount);
    } else {
      wItemRepository.updateWarehouseItemQuantity(warehouseItem, amount);
    }
  }
}
