package shopapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AddressTest {

    @Test
    public void createAddress() {
        Address address = new Address();
        address.setStreet("Mleczna");
        address.setCity("Warszawa");
        address.setZipCode("00-001");

        assertEquals("Mleczna", address.getStreet());
        assertEquals("Warszawa", address.getCity());
        assertEquals("00-001", address.getZipCode());
    }
}
