package io.github.gabiruzio.libraryapi.service;

import io.github.gabiruzio.libraryapi.model.Client;
import io.github.gabiruzio.libraryapi.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository repository;
    private final PasswordEncoder encoder;

    public Client save(Client client) {
        if(client.getId() != null && repository.existsById(client.getId())) {
            throw new RuntimeException("Client with id " + client.getId() + " already exists");
        }
        String encodedPassword = encoder.encode(client.getClientSecret());
        client.setClientSecret(encodedPassword);
        return repository.save(client);
    }

    public Client findByClientId(String clientId) {
        return repository.findByClientId(clientId);
    }
}
