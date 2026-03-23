package io.github.gabiruzio.libraryapi.service;

import io.github.gabiruzio.libraryapi.model.User;
import io.github.gabiruzio.libraryapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public void save(User user) {
        String password = encoder.encode(user.getPassword());
        user.setPassword(password);
        repository.save(user);
    }

    public User findByLogin(String login) {
        return repository.findByLogin(login);
    }

    public User findByEmail(String email) {
        return repository.findByEmail(email);
    }

}
