package io.github.gabiruzio.libraryapi.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record UserDTO(
        @NotBlank(message = "required field")
        String login,

        @NotBlank(message = "required field")
        @Email(message = "invalid")
        String email,

        @NotBlank(message = "required field")
        String password,

        List<String> roles) {
}
