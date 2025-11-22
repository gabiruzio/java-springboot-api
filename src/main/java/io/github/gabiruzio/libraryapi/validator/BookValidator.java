package io.github.gabiruzio.libraryapi.validator;

import io.github.gabiruzio.libraryapi.exceptions.DuplicatedRegisterException;
import io.github.gabiruzio.libraryapi.exceptions.InvalidFieldException;
import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.chrono.ChronoPeriod;
import java.time.chrono.Chronology;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalField;
import java.time.temporal.TemporalUnit;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BookValidator {

    private static final int YEAR_REQUIRED_PRICE = 2020;

    private final BookRepository repository;

    public void validate(Book book) {
        if(existsWithThisIsbn(book)) {
            throw new DuplicatedRegisterException("ISBN already exists");
        }

        if(isPriceRequired(book)) {
            throw new InvalidFieldException("Price",  "required for books with publication date after 2020");
        }
    }

    public boolean existsWithThisIsbn(Book book) {
        Optional<Book> bookFound = repository.findByIsbn(book.getIsbn());

        if(book.getId() == null) {
            return bookFound.isPresent();
        }

        return bookFound
                .map(Book::getId)
                .stream()
                .anyMatch(id -> !id.equals(book.getId()));
    }

    public boolean isPriceRequired(Book book) {
        return book.getPrice() == null &&
                book.getPublicationDate().getYear() >= YEAR_REQUIRED_PRICE;
    }
}
