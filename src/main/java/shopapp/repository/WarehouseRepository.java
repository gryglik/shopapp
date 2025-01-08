package shopapp.repository;

import jakarta.persistence.EntityManager;
import shopapp.model.Item;
import shopapp.model.Warehouse;


public class WarehouseRepository {
    public Warehouse getWarehouseById(int id) {
        EntityManager em = DatabaseManager.getEmf().createEntityManager();
        Warehouse warehouse = null;
        try {
            warehouse = em.find(Warehouse.class, id);
        } finally {
            em.close();
        }
        return warehouse;
    }
}
