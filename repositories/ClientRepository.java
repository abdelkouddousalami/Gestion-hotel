package repositories;

import domain.Client;
import java.util.*;

public interface ClientRepository {
    void save(Client client);
    Optional<Client> findByEmail(String email);
    void update(Client client);
}
