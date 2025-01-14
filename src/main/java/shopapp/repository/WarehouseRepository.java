package shopapp.repository;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import shopapp.model.Warehouse;


public class WarehouseRepository {
    public List<Warehouse> findAll() {
        EntityManager em = DatabaseManager.getEmf().createEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();

        CriteriaQuery<Warehouse> query = cb.createQuery(Warehouse.class);
        query.select(query.from(Warehouse.class));

        List<Warehouse> warehouses = em.createQuery(query).getResultList();
        em.close();

        return warehouses;
    }

    public Warehouse getWarehouseById(int id) {
        try (EntityManager em = DatabaseManager.getEmf().createEntityManager()) {
            return em.find(Warehouse.class, id);
        }
    }
}
