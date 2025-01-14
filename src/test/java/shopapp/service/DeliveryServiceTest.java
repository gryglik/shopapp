package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.model.Address;
import shopapp.model.Delivery;

public class DeliveryServiceTest {
  @Test
  public void createBasic() {
    DeliveryService deliveryService = new DeliveryService();
    AddressService addressService = new AddressService();

    Address address = addressService.getAddressById(1);
    Delivery delivery = deliveryService.create(new Delivery(null, Delivery.DeliveryType.COURIER, address));

    assertTrue(delivery.getId() != null);

    Delivery foundDelivery = deliveryService.findById(delivery.getId());
    assertEquals(Delivery.DeliveryType.COURIER, foundDelivery.getType());
    assertEquals(address.getId(), foundDelivery.getAddress().getId());
  }
}
