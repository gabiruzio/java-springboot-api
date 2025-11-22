package io.github.gabiruzio.libraryapi.repository;

import io.github.gabiruzio.libraryapi.model.Author;
import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.model.BookGenre;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID>, JpaSpecificationExecutor<Book> {

    // query method
    List<Book> findByAuthor(Author author);


    List<Book> findByTitle(String title);
    Optional<Book> findByIsbn(String isbn);
    List<Book> findByTitleAndPrice(String title, BigDecimal price);

    @Query("SELECT b FROM Book as b WHERE b.genre = :genre")
    List<Book> findByGenre(String genre);

    @Query("""
        select b
        from Book b
        join b.author a
        where b.genre = :genre
          and a.nationality = :nationality
        order by b.genre asc
        """)
    List<Book> findByGenreAndNationality(@Param("genre") BookGenre genre,
                                                @Param("nationality") String nationality);

    @Modifying
    @Transactional
    @Query("delete from Book where genre = ?1 ")
    void deleteByGenre(BookGenre genre);

    @Modifying
    @Transactional
    @Query(" update Book set publicationDate = ?1 ")
    void updatePublicationDate(LocalDate publicationDate);

    boolean existsByAuthor(Author author);
}
