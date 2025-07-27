package com.fernandorocha.apirestdozero.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fernandorocha.apirestdozero.controller.dto.AuthenticateUserRequestDTO;
import com.fernandorocha.apirestdozero.controller.dto.AuthenticateUserResponseDTO;
import com.fernandorocha.apirestdozero.service.AuthenticateService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
@Validated
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticateService authenticateService;

    @PostMapping("/login")
    @Operation(summary = "Authenticate user")
    public ResponseEntity<AuthenticateUserResponseDTO> authenticate(
            @RequestBody @Valid AuthenticateUserRequestDTO authenticateUserRequestDTO) {
        String accessToken = authenticateService.authenticate(
                authenticateUserRequestDTO.username(),
                authenticateUserRequestDTO.password());

        var response = new AuthenticateUserResponseDTO(accessToken);
        return ResponseEntity.ok(response);
    }

}
