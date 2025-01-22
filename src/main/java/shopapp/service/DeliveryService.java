package shopapp.service;

import jakarta.persistence.EntityManager;
import shopapp.model.Delivery;
import shopapp.repository.DatabaseManager;
import shopapp.repository.DeliveryRepository;

public class DeliveryService {
  public void create(Delivery delivery) {
    DeliveryRepository deliveryRepository = new DeliveryRepository();
    deliveryRepository.create(delivery);
  }

  public Delivery findById(Integer id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      return em.find(Delivery.class, id);
    } finally {
      em.close();
    }
  }
}
