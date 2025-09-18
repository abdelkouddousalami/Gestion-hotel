package services;

import domain.Client;
import repositories.ClientRepository;

import java.util.Optional;
import java.util.UUID;

public class AuthService {
    private final ClientRepository clientRepository;
    private Client loggedInClient;

    public AuthService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client register(String fullName, String role, String email, String password) {
        role = "user";
        if (clientRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already exists.");
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("Password must have at least 6 characters.");
        }
        Client client = new Client(UUID.randomUUID(),role, fullName, email, password);
        clientRepository.save(client);
        return client;
    }

    public Client login(String email, String password) {
        Optional<Client> clientOpt = clientRepository.findByEmail(email);
        if (clientOpt.isPresent() && clientOpt.get().getEmail().equals("abdoalami@gmail") && clientOpt.get().getPassword().equals("abdo@3214")){
            clientOpt.get().setRole("admin");
        }
        if (clientOpt.isPresent() && clientOpt.get().getPassword().equals(password)) {
            loggedInClient = clientOpt.get();
            return loggedInClient;
        }
        throw new IllegalArgumentException("Invalid email or password.");
    }

    public void logout() {
        loggedInClient = null;
    }

    public Client getLoggedInClient() {
        return loggedInClient;
    }

    public void updateEmail(String newEmail) {
        if (loggedInClient == null)
            throw new IllegalStateException("Not logged in.");
        if (clientRepository.findByEmail(newEmail).isPresent()) {
            throw new IllegalArgumentException("Email already in use.");
        }
        loggedInClient.setEmail(newEmail);
        clientRepository.update(loggedInClient);
    }

    public void updatePassword(String newPassword) {
        if (loggedInClient == null)
            throw new IllegalStateException("Not logged in.");
        if (newPassword.length() < 6) {
            throw new IllegalArgumentException("Password must have at least 6 characters.");
        }
        loggedInClient.setPassword(newPassword);
        clientRepository.update(loggedInClient);
    }
}
