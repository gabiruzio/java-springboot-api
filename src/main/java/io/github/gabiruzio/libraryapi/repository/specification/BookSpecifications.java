package io.github.gabiruzio.libraryapi.repository.specification;

import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.model.BookGenre;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class BookSpecifications {

    public static Specification<Book> isbnEqual(String isbn) {
        return (root, query, cb) -> cb.equal(root.get("isbn"), isbn);
    }

    public static Specification<Book> titleLike(String title) {
        return (root, query, cb) ->
                cb.like( cb.upper(root.get("title")), "%" + title.toUpperCase() + "%" );
    }

    public static Specification<Book> genreEqual(BookGenre genre) {
        return (root, query, cb) -> cb.equal(root.get("genre"), genre);
    }

    public static Specification<Book> publicationYearEqual(Integer publicationYear) {
        // + and to_char(publication_date, 'YYYY') = :publicationYear
        return (root, query, cb) ->
                cb.equal(cb.function("to_char", String.class, root.get("publicationDate"), cb.literal("yyyy")), publicationYear.toString());
    }

    public static Specification<Book> authorNameLike(String name) {
        return (root, query, cb) -> {
            //return cb.like(cb.upper(root.get("author").get("name")), "%" + name.toUpperCase() + "%");

            Join<Object, Object> joinAuthor = root.join("author", JoinType.LEFT);

            return cb.like( cb.upper(joinAuthor.get("name")), "%" + name.toUpperCase() + "%");
        };
    }
}
