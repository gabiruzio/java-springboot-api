package io.github.gabiruzio.libraryapi.controller.dto;

import io.github.gabiruzio.libraryapi.model.BookGenre;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record SearchResultBookDTO(
        UUID id,
        String isbn,
        String title,
        LocalDate publicationDate,
        BookGenre genre,
        BigDecimal price,
        AuthorDTO author) {
}
