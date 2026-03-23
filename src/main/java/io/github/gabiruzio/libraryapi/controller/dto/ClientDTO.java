package io.github.gabiruzio.libraryapi.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ClientDTO(

        @NotBlank(message = "required field")
        String clientId,

        @NotBlank(message = "required field")
        String clientSecret,

        @NotBlank(message = "required field")
        String redirectURI,

        String scope
) {
}
