package io.github.gabiruzio.libraryapi.controller;

import io.github.gabiruzio.libraryapi.controller.dto.UserDTO;
import io.github.gabiruzio.libraryapi.controller.mappers.UserMapper;
import io.github.gabiruzio.libraryapi.model.User;
import io.github.gabiruzio.libraryapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;
    private final UserMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void save(@RequestBody @Valid UserDTO dto) {
        User user = mapper.toEntity(dto);
        service.save(user);
    }

}
