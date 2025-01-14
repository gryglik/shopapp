package shopapp.service;

import java.util.List;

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

    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }
}
