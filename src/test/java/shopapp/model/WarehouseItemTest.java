package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class WarehouseItemTest {

  @Test
  public void createWarehouseItemTest() {
    Item item = new Item(1, "chair", 199, "blue", 60, 70, 150);
    Address address = new Address(1, "Miodowa 8", "Warszawa", "09-875");
    Warehouse warehouse = new Warehouse(1, "Sklep", address);
    WarehouseItem wItem = new WarehouseItem(1, 5, item, warehouse);

    assertTrue(wItem.getId() == 1);
    assertTrue(wItem.getQuantity() == 5);
    Item fetchedItem = wItem.getItem();
    assertTrue(fetchedItem.getId() == 1);
  }
}
