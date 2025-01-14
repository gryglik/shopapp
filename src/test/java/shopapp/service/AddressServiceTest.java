package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import shopapp.model.Address;

public class AddressServiceTest {
  @Test
  public void createBasic() {
    AddressService addressService = new AddressService();
    Address address = new Address(null, "Mleczna", "Warszawa", "02-123");
    addressService.create(address);
    assertTrue(address.getId() != null);
    Address foundAddress = addressService.getAddressById(address.getId());

    assertEquals("Mleczna", foundAddress.getStreet());
    assertEquals("Warszawa", foundAddress.getCity());
    assertEquals("02-123", foundAddress.getZipCode());
  }
}
