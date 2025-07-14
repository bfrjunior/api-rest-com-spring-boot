package com.fernandorocha.apirestdozero.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fernandorocha.apirestdozero.controller.dto.CreateUserRequestDTO;
import com.fernandorocha.apirestdozero.controller.dto.CreateUserResponseDTO;
import com.fernandorocha.apirestdozero.service.UserService;
import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/users")
@Validated
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<CreateUserResponseDTO> createUser(
            @Valid @RequestBody CreateUserRequestDTO createUserRequestDTO) {
        var command = new CreateUserCommand(
                createUserRequestDTO.name(),
                createUserRequestDTO.email(),
                createUserRequestDTO.password());

        var userID = this.userService.createUser(command);

        var reposne = new CreateUserResponseDTO(userID);
        return ResponseEntity.ok(reposne);
    }

}
