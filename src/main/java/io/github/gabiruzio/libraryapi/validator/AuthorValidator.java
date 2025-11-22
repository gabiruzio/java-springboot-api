package io.github.gabiruzio.libraryapi.validator;

import io.github.gabiruzio.libraryapi.exceptions.DuplicatedRegisterException;
import io.github.gabiruzio.libraryapi.model.Author;
import io.github.gabiruzio.libraryapi.repository.AuthorRepository;
import org.apache.catalina.startup.Tomcat;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuthorValidator {

    private AuthorRepository repository;

    public AuthorValidator(AuthorRepository repository) {
        this.repository = repository;
    }

    public void validate(Author author) {
        if(isAuthorRegistered(author)) {
            throw new DuplicatedRegisterException("Author is already registered");
        }
    }

    private boolean isAuthorRegistered(Author author) {
        Optional<Author> opAuthor = repository.findByNameAndBirthDateAndNationality(
                author.getName(),
                author.getBirthDate(),
                author.getNationality()
        );

        if(author.getId() == null) { // for register cases
            return opAuthor.isPresent();
        }

        return opAuthor.isPresent() && !author.getId().equals(opAuthor.get().getId()); // for updates cases
    }
}
