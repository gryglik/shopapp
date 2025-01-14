package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import shopapp.model.Warehouse.WarehouseType;

public class WarehouseTest {
    @Test
    public void createWarehouse() {
        Address address = new Address(1,"Mleczna","Warszawa","00-001");
        Warehouse warehouse = new Warehouse();
        warehouse.setName("test");
        warehouse.setType(WarehouseType.INSTORE);
        warehouse.setAddress(address);

        assertEquals("test", warehouse.getName());
        assertEquals("Mleczna", warehouse.getAddress().getStreet());
        assertEquals(warehouse.getAddress(), address);
    }
}
