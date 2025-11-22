package io.github.gabiruzio.libraryapi.controller.mappers;

import io.github.gabiruzio.libraryapi.controller.dto.RegisterBookDTO;
import io.github.gabiruzio.libraryapi.controller.dto.SearchResultBookDTO;
import io.github.gabiruzio.libraryapi.model.Book;
import io.github.gabiruzio.libraryapi.repository.AuthorRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring", uses = AuthorMapper.class)
public abstract class BookMapper {

    @Autowired
    AuthorRepository authorRepository;

    //BookMapper INSTANCE = Mappers.getMapper(BookMapper.class); // somente para interface

    // mapear de UUID para Entidade
    @Mapping(target = "author", expression = "java( authorRepository.findById(dto.authorId()).orElse(null) )")
    public abstract Book toEntity(RegisterBookDTO dto);

    // SearchResultBookDTO tem AuthorDTO, e Book tem Author, AuthorMapper vai converter
    public abstract SearchResultBookDTO toDTO(Book book);
}
