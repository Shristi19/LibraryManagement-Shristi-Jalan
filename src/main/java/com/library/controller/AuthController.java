// ============= AuthController.java =============
package com.library.controller;


import com.library.domain.enums.UserRole;
import com.library.dto.response.ApiResponse;
import com.library.dto.response.AuthResponse;
import com.library.dto.request.LoginRequest;
import com.library.dto.request.RegisterRequest;
import com.library.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication and registration endpoints")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/client")
    @Operation(summary = "Register a new client")
    public ResponseEntity<ApiResponse<AuthResponse>> registerClient(
            @Valid @RequestBody RegisterRequest request
    ) {
        AuthResponse response = authService.register(request, UserRole.CLIENT);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Client registered successfully", response));
    }

    @PostMapping("/register/librarian")
    @Operation(summary = "Register a new librarian")
    public ResponseEntity<ApiResponse<AuthResponse>> registerLibrarian(
            @Valid @RequestBody RegisterRequest request
    ) {
        AuthResponse response = authService.register(request, UserRole.LIBRARIAN);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Librarian registered successfully", response));
    }

    @PostMapping("/login")
    @Operation(summary = "Login to the system")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }
}
