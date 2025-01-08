package shopapp.repository;

import jakarta.persistence.EntityManager;
import shopapp.model.Item;
import shopapp.model.Warehouse;


public class WarehouseRepository {
    public Warehouse getWarehouseById(int id) {
        try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
            return em.find(Warehouse.class, id);
        }
    }
}
