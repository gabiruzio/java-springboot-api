package io.github.gabiruzio.libraryapi.repository;

import io.github.gabiruzio.libraryapi.model.Author;
import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.model.BookGenre;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    @Test
    public void searchTest() {
        UUID id = UUID.fromString("0369fa82-64b1-4b73-8a5c-d89430500d14");
        Optional<Book> opBook = bookRepository.findById(id);
        if(opBook.isEmpty()) {
            System.out.println("Book not found");
            return;
        }
        Book book = opBook.get();
        System.out.println(book);
    }

    @Test
    public void saveTest() {
        UUID authorId = UUID.fromString("56005dcc-0cea-486b-ae5c-5cfdcfc0b8bc");
        Optional<Author> author = authorRepository.findById(authorId);

        if(!author.isPresent()) {
            System.out.println("Author not found");
            return;
        }

        Book book = new Book();
        book.setAuthor(author.get());
        book.setTitle("OVNI");
        book.setGenre(BookGenre.FICTION);
        book.setIsbn("1234567890");
        book.setPrice(BigDecimal.valueOf(49.99));
        book.setPublicationDate(LocalDate.of(1900, 12, 25));
        bookRepository.save(book);
    }

    @Test
    public void saveCascadeTest() {
        Author author = new Author();
        author.setName("joao do corre");
        author.setNationality("brazil");
        author.setBirthDate(LocalDate.of(1900, 12, 25));

        Book book = new Book();
        book.setAuthor(author);
        book.setTitle("fumaca");
        book.setGenre(BookGenre.BIOGRAPHY);
        book.setIsbn("1234567890");
        book.setPrice(BigDecimal.valueOf(49.99));
        book.setPublicationDate(LocalDate.of(1900, 12, 25));
        bookRepository.save(book);
    }

    @Test
    public void updateTest() {
        UUID id = UUID.fromString("");
        Optional<Book> opBook = bookRepository.findById(id);

        if(!opBook.isPresent()) {
            System.out.println("Book not found");
            return;
        }

        Book book = opBook.get();

        book.setTitle("Real Battle");
        book.setGenre(BookGenre.FANTASY);
        book.setIsbn("1234567890");
        book.setPrice(BigDecimal.valueOf(99.99));
        book.setPublicationDate(LocalDate.of(1500, 01, 12));

        bookRepository.save(book);
        System.out.println("Book updated");
    }

    @Test
    public void updateAuthorTest() {
        UUID id = UUID.fromString("0369fa82-64b1-4b73-8a5c-d89430500d14");
        Optional<Book> opBook = bookRepository.findById(id);

        if(opBook.isEmpty()) {
            System.out.println("Book not found");
            return;
        }

        UUID authorId = UUID.fromString("7362841f-b96a-45aa-8c95-6416ad02d112");
        Optional<Author> opAuthor = authorRepository.findById(authorId);

        if(opAuthor.isEmpty()) {
            System.out.println("Author not found");
            return;
        }

        Author author = opAuthor.get();
        Book book = opBook.get();

        book.setAuthor(author);
        book.setTitle("Real Battle");
        book.setGenre(BookGenre.FANTASY);
        book.setIsbn("1234567890");
        book.setPrice(BigDecimal.valueOf(99.99));
        book.setPublicationDate(LocalDate.of(1500, 2, 11));

        bookRepository.save(book);
        System.out.println("Book updated");
    }

    @Test
    public void deleteTest() {
        UUID id = UUID.fromString("85de88c9-c8c1-4e06-9eb2-27341798b4ad");
        Optional<Book> opBook = bookRepository.findById(id);
        if(opBook.isEmpty()) {
            System.out.println("Book not found");
            return;
        }
        Book book = opBook.get();
        bookRepository.delete(book);
        System.out.println("Book deleted");
    }

    @Test
    public void findByTitleTest() {
        List<Book> books = bookRepository.findByTitle("Real Battle");
        books.forEach(System.out::println);
    }

    @Test
    public void findByTitleAndPriceTest() {
        List<Book> books = bookRepository.findByTitleAndPrice("Real Battle", BigDecimal.valueOf(99.99));
        books.forEach(System.out::println);
    }

    @Test
    public void findByGenreAndNationalityTest() {
        List<Book> books = bookRepository.findByGenreAndNationality(BookGenre.FICTION, "USA");
        books.forEach(System.out::println);
    }

    @Test
    public void deleteByGenreTest() {
        bookRepository.deleteByGenre(BookGenre.FICTION);
    }


    @Test
    public void updatePublicationDateTest() {
        bookRepository.updatePublicationDate(LocalDate.of(2000, 5, 5));
    }
}
