package io.github.gabiruzio.libraryapi.exceptions;

import lombok.Getter;

public class InvalidFieldException extends RuntimeException {

    @Getter
    private String field;

    public InvalidFieldException() {}

    public InvalidFieldException(String field, String message) {
        super(message);
        this.field = field;
    }

}
