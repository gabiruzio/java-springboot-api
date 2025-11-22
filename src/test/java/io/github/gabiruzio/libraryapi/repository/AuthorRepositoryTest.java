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
public class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private BookRepository bookRepository;

    //@Test
    public void saveTest() {
        Author author = new Author();
        author.setName("John Doe");
        author.setNationality("USA");
        author.setBirthDate(LocalDate.of(1950, 1, 31));

        var authorSaved = authorRepository.save(author);
        System.out.println("autor salvo: " + authorSaved.getId());
    }

    @Test
    public void updateTest() {
        System.out.println("running update");
        UUID id = UUID.fromString("7362841f-b96a-45aa-8c95-6416ad02d112");
        Optional<Author> author = authorRepository.findById(id);
        if(author.isPresent()) {
            author.get().setName("Mario John");
            authorRepository.save(author.get());
        }
    }

    @Test
    public void listTest() {
        List<Author> authors = authorRepository.findAll();
        for (Author author : authors) {
            System.out.println(author.toString());
        }
    }

    @Test
    public void countTest() {
        System.out.println(authorRepository.count());
    }

    @Test
    public void deleteTest() {
        UUID id = UUID.fromString("282a08bc-9487-4d3d-aec0-a84ac77ada4d");
        if(authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
        }
    }

    @Test
    public void saveAuthorWithBooksTest() {
        Author author = new Author();
        author.setName("Chupinksi trotskyio");
        author.setNationality("URSS");
        author.setBirthDate(LocalDate.of(1920, 1, 31));

        Book book = new Book();
        book.setAuthor(author);
        book.setIsbn("978-3-16-148410-0");
        book.setPrice(BigDecimal.valueOf(220.21));
        book.setGenre(BookGenre.BIOGRAPHY);
        book.setTitle("My War");
        book.setPublicationDate(LocalDate.of(1960, 1, 31));

        author.getBooks().add(book);
        authorRepository.save(author);
        bookRepository.save(book);
    }


    @Test
    public void showBooksTest() {
        Optional<Author> opAuthor = authorRepository.findById(UUID.fromString("7362841f-b96a-45aa-8c95-6416ad02d112"));
        if(opAuthor.isEmpty()) {
            System.out.println("Author not found");
            return;
        }

        Author author = opAuthor.get();

        List<Book> books = bookRepository.findByAuthor(author);
        author.setBooks(books);

        //System.out.println(author.toString());
        author.getBooks().forEach(System.out::println);
    }
}
