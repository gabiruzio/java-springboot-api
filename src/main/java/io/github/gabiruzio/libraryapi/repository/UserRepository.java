package io.github.gabiruzio.libraryapi.repository;

import io.github.gabiruzio.libraryapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    User findByLogin(String login);
    User findByEmail(String email);
}
