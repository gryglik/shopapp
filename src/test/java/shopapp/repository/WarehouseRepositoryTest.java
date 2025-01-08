package shopapp.repository;

import org.junit.jupiter.api.Test;
import shopapp.model.Warehouse;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WarehouseRepositoryTest {
    @Test
    public void testGetWarehouseById() {
        WarehouseRepository repo = new WarehouseRepository();
        Warehouse w = repo.getWarehouseById(2);

        assertEquals("Sklep", w.getName());
    }
}
