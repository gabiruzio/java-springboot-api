package io.github.gabiruzio.libraryapi.controller;

import io.github.gabiruzio.libraryapi.controller.dto.ClientDTO;
import io.github.gabiruzio.libraryapi.controller.mappers.ClientMapper;
import io.github.gabiruzio.libraryapi.model.Client;
import io.github.gabiruzio.libraryapi.repository.ClientRepository;
import io.github.gabiruzio.libraryapi.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;
    private final ClientMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize( "hasRole('ADMIN')")
    public void save(@RequestBody ClientDTO clientDTO) {
        Client client = mapper.toEntity(clientDTO);
        System.out.println(client);
        service.save(client);
    }

}
