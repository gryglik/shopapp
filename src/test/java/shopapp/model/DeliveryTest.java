package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class DeliveryTest {
  @Test
  public void createDelivery() {
    Address address = new Address(1, "Mleczna", "Warszawa", "00-001");
    Delivery delivery = new Delivery(1, Delivery.DeliveryType.COURIER, address);

    assertEquals(Delivery.DeliveryType.COURIER, delivery.getType());
    assertEquals(address, delivery.getAddress());
  }

}
