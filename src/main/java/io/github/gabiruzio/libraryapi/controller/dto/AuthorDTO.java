package io.github.gabiruzio.libraryapi.controller.dto;

import io.github.gabiruzio.libraryapi.model.Author;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record AuthorDTO(
        UUID id,

        @NotBlank(message = "required field")
        @Size(max = 100, min = 3, message = "size out limit, must be between 3 and 100")
        String name,

        @Past(message = "data must be past")
        @NotNull(message = "required field")
        LocalDate birthDate,

        @NotBlank(message = "required field")
        @Size(max = 50, min = 2, message = "size out limit, must be between 2 and 50")
        String nationality) {

}
