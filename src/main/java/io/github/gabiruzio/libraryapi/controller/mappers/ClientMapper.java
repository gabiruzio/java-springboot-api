package io.github.gabiruzio.libraryapi.controller.mappers;

import io.github.gabiruzio.libraryapi.controller.dto.ClientDTO;
import io.github.gabiruzio.libraryapi.model.Client;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    static ClientMapper INSTANCE =  Mappers.getMapper(ClientMapper.class);

    Client toEntity(ClientDTO dto);
    ClientDTO toDTO(Client client);
}
