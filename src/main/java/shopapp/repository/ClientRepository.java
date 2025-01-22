package shopapp.repository;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import shopapp.model.Client;

public class ClientRepository {
  public List<Client> findAll() {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    CriteriaBuilder cb = em.getCriteriaBuilder();

    List<Client> clients;

    try {
      CriteriaQuery<Client> query = cb.createQuery(Client.class);
      clients = em.createQuery(query.select(query.from(Client.class))).getResultList();
    } catch (Exception e) {
      throw new RuntimeException("Failed to retrieve clients", e);
    } finally {
      em.close();
    }

    return clients;
  }

  public Client findById(int id) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();
    Client client;

    try {
        client = em.find(Client.class, id);
        if (client == null) {
            throw new RuntimeException("Client with ID " + id + " not found.");
        }
    } catch (Exception e) {
        throw new RuntimeException("Failed to retrieve client with ID: " + id, e);
    } finally {
        em.close();
    }

    return client;
}

  public void create(Client client) {
    EntityManager em = DatabaseManager.getEmf().createEntityManager();

    try {
      em.getTransaction().begin();
      em.persist(client);
      em.getTransaction().commit();
    } catch (Exception e) {
      if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
      }
      throw new RuntimeException("Failed to create client: " + client, e);
    } finally {
      em.close();
    }
  }
}
