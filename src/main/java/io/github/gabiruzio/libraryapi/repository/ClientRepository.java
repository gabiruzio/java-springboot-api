package io.github.gabiruzio.libraryapi.repository;

import io.github.gabiruzio.libraryapi.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    Client findByClientId(String clientId);
}
