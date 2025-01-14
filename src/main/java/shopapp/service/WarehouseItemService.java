package shopapp.service;

import java.util.List;

import shopapp.model.Item;
import shopapp.model.Warehouse;
import shopapp.model.WarehouseItem;
import shopapp.repository.ItemRepository;
import shopapp.repository.WarehouseItemRepository;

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
    WarehouseService warehouseService = new WarehouseService();
    Warehouse warehouse = warehouseService.getWarehouseById(warehouseId);

    if (item == null) throw new IllegalArgumentException("Produkt o id " + itemId + " nie istnieje.");

    WarehouseItem warehouseItem = wItemRepository.findByItemAndWarehouse(item, warehouse);

    if (warehouseItem == null) {
      WarehouseItem wItem = new WarehouseItem();
      wItem.setItem(item);
      wItem.setWarehouse(warehouse);
      wItem.setQuantity(amount);
      wItemRepository.create(wItem);
    } else {
      amount += warehouseItem.getQuantity();
      warehouseItem.setQuantity(amount);
      wItemRepository.update(warehouseItem);
    }
  }

  public Integer getAmountOfItemInWarehouse(Item item, int warehouseId) {
    WarehouseService warehouseService = new WarehouseService();
    Warehouse warehouse = warehouseService.getWarehouseById(warehouseId);

    WarehouseItem warehouseItem = wItemRepository.findByItemAndWarehouse(item, warehouse);
    if (warehouseItem == null) return 0;
    return warehouseItem.getQuantity();
  }

  public void update(WarehouseItem item) {
    wItemRepository.update(item);
  }

  public WarehouseItem findByItemAndWarehouse(Item item, Warehouse warehouse){
    return wItemRepository.findByItemAndWarehouse(item, warehouse);
  }

  public void delete(WarehouseItem item){
    wItemRepository.delete(item);
  }
}
