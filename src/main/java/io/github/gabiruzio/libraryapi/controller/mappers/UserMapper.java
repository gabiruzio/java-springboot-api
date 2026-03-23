package io.github.gabiruzio.libraryapi.controller.mappers;

import io.github.gabiruzio.libraryapi.controller.dto.UserDTO;
import io.github.gabiruzio.libraryapi.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    static UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User toEntity(UserDTO dto);
    UserDTO toDto(User dto);
}
