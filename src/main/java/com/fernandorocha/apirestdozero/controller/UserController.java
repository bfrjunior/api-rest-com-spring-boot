package com.fernandorocha.apirestdozero.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fernandorocha.apirestdozero.controller.dto.CreateUserRequestDTO;
import com.fernandorocha.apirestdozero.controller.dto.CreateUserResponseDTO;
import com.fernandorocha.apirestdozero.controller.dto.GetUserByIDResponseDTO;
import com.fernandorocha.apirestdozero.service.UserService;
import com.fernandorocha.apirestdozero.service.dto.CreateUserCommand;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/users")
@Validated
@RequiredArgsConstructor
@Tag(name = "User")
public class UserController {
    private final UserService userService;

    @PostMapping
    @Operation(summary = "Create a new user")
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

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<GetUserByIDResponseDTO> getUserByID(@PathVariable UUID id) {
        var userDTO = this.userService.getUserByID(id);

        var response = new GetUserByIDResponseDTO(
                userDTO.id(),
                userDTO.name(),
                userDTO.email(),
                userDTO.createdAt().toString(),
                userDTO.updatedAt().toString());

        return ResponseEntity.ok(response);
    }

}
