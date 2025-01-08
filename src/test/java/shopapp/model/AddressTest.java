package shopapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AddressTest {

    @Test
    public void createAddress() {
        Address address = new Address();
        address.setStreet("Mleczna");
        address.setCity("Warszawa");
        address.setZip_code("00-001");

        assertEquals("Mleczna", address.getStreet());
        assertEquals("Warszawa", address.getCity());
        assertEquals("00-001", address.getZip_code());
    }
}
