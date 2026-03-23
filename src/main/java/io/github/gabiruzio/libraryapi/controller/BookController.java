package io.github.gabiruzio.libraryapi.controller;

import io.github.gabiruzio.libraryapi.controller.dto.ErrorResponse;
import io.github.gabiruzio.libraryapi.controller.dto.RegisterBookDTO;
import io.github.gabiruzio.libraryapi.controller.dto.SearchResultBookDTO;
import io.github.gabiruzio.libraryapi.controller.mappers.BookMapper;
import io.github.gabiruzio.libraryapi.exceptions.DuplicatedRegisterException;
import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.model.BookGenre;
import io.github.gabiruzio.libraryapi.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor // autowired com construtor
@RequestMapping("/books")
public class BookController implements GenericController {

    private final BookService service;
    private final BookMapper mapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Void> save(@RequestBody @Valid RegisterBookDTO dto) {
        Book book = mapper.toEntity(dto);
        service.save(book);
        URI url = generateHeaderLocation(book.getId());

        return ResponseEntity.created(url).build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<SearchResultBookDTO> get(@PathVariable("id") String id) {
        return service.findById(UUID.fromString(id))
                .map(book -> {
                    return ResponseEntity.ok(mapper.toDTO(book));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        return service.findById(UUID.fromString(id))
                .map(book -> {
                    service.delete(book);
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Page<SearchResultBookDTO>> search(
            @RequestParam(value = "isbn", required = false) String isbn,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "author-name", required = false) String authorName,
            @RequestParam(value = "genre", required = false) BookGenre genre,
            @RequestParam(value = "publication-year", required = false) Integer publicationYear,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "page-size", defaultValue = "10") Integer pageSize
    ) {
        Page<Book> result = service.search(isbn, title, authorName, genre, publicationYear, page, pageSize);
        Page<SearchResultBookDTO> list = result.map(mapper::toDTO);
        return ResponseEntity.ok(list);
    }

    @PutMapping("{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> update(@PathVariable("id") String id, @RequestBody RegisterBookDTO dto) {
        return service.findById(UUID.fromString(id))
                .map(book -> {
                    Book bookUpdated = mapper.toEntity(dto);

                    book.setPublicationDate(bookUpdated.getPublicationDate());
                    book.setIsbn(bookUpdated.getIsbn());
                    book.setPrice(bookUpdated.getPrice());
                    book.setGenre(bookUpdated.getGenre());
                    book.setTitle(bookUpdated.getTitle());
                    book.setAuthor(bookUpdated.getAuthor());

                    service.update(book);

                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
