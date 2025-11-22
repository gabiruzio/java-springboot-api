package io.github.gabiruzio.libraryapi.service;

import io.github.gabiruzio.libraryapi.model.Author;
import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.model.BookGenre;
import io.github.gabiruzio.libraryapi.repository.AuthorRepository;
import io.github.gabiruzio.libraryapi.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class TransactionService {

    @Autowired
    private AuthorRepository authorRepository;
    @Transactional
    public void execute() {
        Author author = new Author();
        author.setName("francisco");
        author.setNationality("Brasileiro");
        author.setBirthDate(LocalDate.of(1951, 1, 1));
        authorRepository.save(author);

        Book book = new Book();
        book.setIsbn("123");
        book.setPrice(BigDecimal.valueOf(100));
        book.setGenre(BookGenre.FANTASY);
        book.setTitle("dom larapio");
        book.setPublicationDate(LocalDate.of(1900, 1, 1));

        book.setAuthor(author);
        bookRepository.save(book);

        //if(author.getName().equals("jose")) {
        //    throw new RuntimeException("Rollback");
        //}
    }

    @Autowired
    private BookRepository bookRepository;

}
