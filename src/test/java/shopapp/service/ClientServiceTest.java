package shopapp.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import shopapp.model.Client;

public class ClientServiceTest {
  @Test
  public void createBasic() {
    Client client = new Client();
    client.setFirstName("Adam");
    client.setLastName("Put");
    client.setEmail("a.put@example.com");
    client.setPhoneNumber("1234567890");

    ClientService clientService = new ClientService();
    clientService.create(client);

    List<Client> clients = clientService.getAll();

    assertTrue(clients.contains(client));
  }
}
