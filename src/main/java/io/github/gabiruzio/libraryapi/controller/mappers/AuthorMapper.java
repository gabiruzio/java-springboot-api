package io.github.gabiruzio.libraryapi.controller.mappers;

import io.github.gabiruzio.libraryapi.controller.dto.AuthorDTO;
import io.github.gabiruzio.libraryapi.model.Author;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    static AuthorMapper INSTANCE = Mappers.getMapper(AuthorMapper.class);

    Author toEntty(AuthorDTO dto);
    AuthorDTO toDTO(Author entity);
}
