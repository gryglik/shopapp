package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import shopapp.model.Address;
import shopapp.model.Delivery;

public class DeliveryServiceTest {
  @Test
  public void createBasic() {
    DeliveryService deliveryService = new DeliveryService();
    AddressService addressService = new AddressService();

    Address address = addressService.getAddressById(1);

    Delivery delivery = new Delivery(null, Delivery.DeliveryType.COURIER, address);
    deliveryService.create(delivery);

    Delivery foundDelivery = deliveryService.findById(delivery.getId());
    assertEquals(foundDelivery, delivery);
  }
}
