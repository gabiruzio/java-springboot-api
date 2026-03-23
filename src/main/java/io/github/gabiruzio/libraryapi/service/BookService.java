package io.github.gabiruzio.libraryapi.service;

import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.model.BookGenre;
import io.github.gabiruzio.libraryapi.model.User;
import io.github.gabiruzio.libraryapi.repository.BookRepository;
import io.github.gabiruzio.libraryapi.repository.specification.BookSpecifications;
import io.github.gabiruzio.libraryapi.security.SecurityService;
import io.github.gabiruzio.libraryapi.validator.BookValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;
    private final BookValidator validator;
    private final SecurityService securityService;

    public Book save(Book book) {
        validator.validate(book);
        User user = securityService.getLoggedUser();
        book.setUser(user);
        return repository.save(book);
    }

    public Optional<Book> findById(UUID id) {
        return repository.findById(id);
    }

    public void delete(Book book) {
        repository.delete(book);
    }
    // isbn, title, author name, genre, publication date
    public Page<Book> search(String isbn, String title, String authorName, BookGenre genre, Integer publicationYear, Integer page, Integer pageSize) {

        // select * from book where 0 = 0
        Specification<Book> specs = Specification.where((root, query, cb) -> cb.conjunction());

        if(isbn != null) {
            // and isbn = :isbn
            specs = specs.and(BookSpecifications.isbnEqual(isbn));
        }

        if(title != null) {
            specs = specs.and(BookSpecifications.titleLike(title));
        }

        if(authorName != null) {
            specs = specs.and(BookSpecifications.authorNameLike(authorName));
        }

        if(genre != null) {
            specs = specs.and(BookSpecifications.genreEqual(genre));
        }

        if(publicationYear != null) {
            specs = specs.and(BookSpecifications.publicationYearEqual(publicationYear));
        }

        Pageable pageable = PageRequest.of(page, pageSize);

        return repository.findAll(specs, pageable);
    }

    public void update(Book book) {
        if(book.getId() == null) {
            throw new IllegalArgumentException("Author id is null");
        }
        validator.validate(book);
        repository.save(book);
    }
}
