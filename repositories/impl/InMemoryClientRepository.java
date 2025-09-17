package repositories.impl;

import domain.Client;
import repositories.ClientRepository;
import java.util.*;

public class InMemoryClientRepository implements ClientRepository {
    private final Map<String, Client> clients = new HashMap<>();

    @Override
    public void save(Client client) {
        clients.put(client.getEmail(), client);
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        return Optional.ofNullable(clients.get(email));
    }

    @Override
    public void update(Client client) {
        clients.put(client.getEmail(), client);
    }
}
