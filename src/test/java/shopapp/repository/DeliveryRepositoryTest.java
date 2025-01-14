package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.model.Address;
import shopapp.model.Delivery;

public class DeliveryRepositoryTest {

  @Test
  public void createBasic() {
    DeliveryRepository deliveryRepository = new DeliveryRepository();
    AddressRepository addressRepository = new AddressRepository();

    Address address = new Address(null, "Mleczna", "Warszawa", "02-123");
    addressRepository.create(address);

    Delivery delivery = new Delivery(null, Delivery.DeliveryType.COURIER, address);
    deliveryRepository.create(delivery);

    assertTrue(delivery.getId() != null);
    Delivery foundDelivery = deliveryRepository.findById(delivery.getId());
    assertEquals(Delivery.DeliveryType.COURIER, foundDelivery.getType());
    assertEquals("Mleczna", foundDelivery.getAddress().getStreet());
    assertEquals("Warszawa", foundDelivery.getAddress().getCity());
    assertEquals("02-123", foundDelivery.getAddress().getZipCode());
  }
}
