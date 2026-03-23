package io.github.gabiruzio.libraryapi.service;

import io.github.gabiruzio.libraryapi.controller.AuthorController;
import io.github.gabiruzio.libraryapi.exceptions.OperationNotAllowedException;
import io.github.gabiruzio.libraryapi.model.Author;
import io.github.gabiruzio.libraryapi.model.User;
import io.github.gabiruzio.libraryapi.repository.AuthorRepository;
import io.github.gabiruzio.libraryapi.repository.BookRepository;
import io.github.gabiruzio.libraryapi.security.SecurityService;
import io.github.gabiruzio.libraryapi.validator.AuthorValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorValidator validator;
    private final BookRepository bookRepository;
    private final SecurityService securityService;

    public Author save(Author author) {
        validator.validate(author);
        User user = securityService.getLoggedUser();
        author.setUser(user);
        return repository.save(author);
    }

    public void update(Author author) {
        if(author.getId() == null){
            throw new IllegalArgumentException("Author id is null");
        }
        validator.validate(author);
        repository.save(author);
    }

    public Optional<Author> findById(UUID id) {
        return repository.findById(id);
    }

    public void delete(Author author) {
        if(hasBook(author)){
            throw new OperationNotAllowedException("Not allowed delete author that have registered books!");
        }
        repository.delete(author);
    }

    public List<Author> search(String name, String nationality) {
        if(name != null && nationality != null) {
            return repository.findByNameAndNationality(name, nationality);
        }
        if(name != null && nationality == null) {
            return repository.findByName(name);
        }
        if(name == null && nationality != null) {
            return repository.findByNationality(nationality);
        }
        return new ArrayList<Author>();
    }

    public List<Author> searchByExample(String name, String nationality) {
        Author author = new Author();
        author.setName(name);
        author.setNationality(nationality);

        ExampleMatcher matcher = ExampleMatcher
                .matching()
                .withIgnorePaths("id", "birthDate", "registrationDate")
                .withIgnoreNullValues()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        Example<Author> example = Example.of(author, matcher);

        return repository.findAll(example);
    }

    public boolean hasBook(Author author) {
        return bookRepository.existsByAuthor(author);
    }
}
