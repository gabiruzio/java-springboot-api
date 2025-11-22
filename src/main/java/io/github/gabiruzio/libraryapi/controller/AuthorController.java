package io.github.gabiruzio.libraryapi.controller;

import io.github.gabiruzio.libraryapi.controller.dto.AuthorDTO;
import io.github.gabiruzio.libraryapi.controller.dto.ErrorResponse;
import io.github.gabiruzio.libraryapi.controller.mappers.AuthorMapper;
import io.github.gabiruzio.libraryapi.exceptions.DuplicatedRegisterException;
import io.github.gabiruzio.libraryapi.exceptions.OperationNotAllowedException;
import io.github.gabiruzio.libraryapi.model.Author;
import io.github.gabiruzio.libraryapi.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("authors")
public class AuthorController implements GenericController {

    private final AuthorService service;
    private final AuthorMapper mapper;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Void> save(@RequestBody @Valid AuthorDTO authorDTO) {
        Author author = mapper.toEntty(authorDTO);//authorDTO.toAuthor();
        service.save(author);

        URI location = generateHeaderLocation(author.getId());

        return ResponseEntity.created(location).build();
    }

    @RequestMapping(method = RequestMethod.GET, path = "{id}")
    public ResponseEntity<AuthorDTO> get(@PathVariable("id") String id) {
        UUID uuid = UUID.fromString(id);

        return service
                .findById(uuid)
                .map(author -> {
                    return ResponseEntity.ok(mapper.toDTO(author));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @RequestMapping(method = RequestMethod.DELETE, path = "{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        UUID uuid = UUID.fromString(id);
        Optional<Author> opAuthor = service.findById(uuid);
        if (opAuthor.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.delete(opAuthor.get());
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<AuthorDTO>> search(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "nationality", required = false) String nationality) {
        return ResponseEntity.ok(
                service.searchByExample(name, nationality)
                        .stream()
                        .map(mapper::toDTO)
                        .collect(Collectors.toList()));
    }

    @RequestMapping(method = RequestMethod.PUT, path = "{id}")
    public ResponseEntity<Void> update(@PathVariable("id") String id, @RequestBody AuthorDTO authorDTO) {
        UUID uuid = UUID.fromString(id);
        Optional<Author> opAuthor = service.findById(uuid);
        if (opAuthor.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Author author = opAuthor.get();

        author.setName(authorDTO.name());
        author.setNationality(authorDTO.nationality());
        author.setBirthDate(authorDTO.birthDate());

        service.update(author);

        return ResponseEntity.noContent().build();
    }
}
