package shopapp.service;

import java.util.List;

import shopapp.model.Client;
import shopapp.repository.ClientRepository;

public class ClientService {
  public List<Client> getAll() {
    ClientRepository clientRepository = new ClientRepository();
    return clientRepository.findAll();
  }

  public Client findById(int id){
    ClientRepository clientRepository = new ClientRepository();
    return clientRepository.findById(id);
  }

  public void create(Client client) {
    ClientRepository clientRepository = new ClientRepository();
    clientRepository.create(client);
  }
}
