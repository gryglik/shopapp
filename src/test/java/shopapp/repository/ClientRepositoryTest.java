package shopapp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Client;

public class ClientRepositoryTest {
  @Test
  public void findAllBasic() {
    ClientRepository clientRepository = new ClientRepository();
    List<Client> clients = clientRepository.findAll();

    Client client1 = clients.get(0);

    assertEquals("Adam", client1.getFirstName());
    assertEquals("Nowak", client1.getLastName());
    assertEquals("a.nowak@example.com", client1.getEmail());
    assertEquals("123456789", client1.getPhoneNumber());
  }

  @Test
  public void createBasic() {
    Client client = new Client();

    client.setFirstName("Adam");
    client.setLastName("Smith");
    client.setEmail("a.smith@example.com");
    client.setPhoneNumber("1234567890");

    ClientRepository clientRepository = new ClientRepository();
    clientRepository.create(client);

    List<Client> clients = clientRepository.findAll();

    assertTrue(clients.contains(client));
  }
}
