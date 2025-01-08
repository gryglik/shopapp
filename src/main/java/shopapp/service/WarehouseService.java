package shopapp.service;

import shopapp.model.Warehouse;
import shopapp.repository.WarehouseRepository;


public class WarehouseService {
    private final WarehouseRepository warehouseRepository;

    public WarehouseService() {
        warehouseRepository = new WarehouseRepository();
    }

    public Warehouse getWarehouseById(int id) {
        return warehouseRepository.getWarehouseById(id);
    }
}
