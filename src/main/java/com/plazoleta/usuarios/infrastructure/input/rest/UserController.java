package com.plazoleta.usuarios.infrastructure.input.rest;

import com.plazoleta.usuarios.application.dto.CreateUserRequest;
import com.plazoleta.usuarios.application.dto.UserResponse;
import com.plazoleta.usuarios.application.handler.UserHandler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserHandler userHandler;

    public UserController(UserHandler userHandler) {
        this.userHandler = userHandler;
    }

    /** ADMIN crea propietarios. */
    @PostMapping("/owners")
    public ResponseEntity<UserResponse> createOwner(@Valid @RequestBody CreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userHandler.createOwner(request));
    }

    /** PROPIETARIO crea empleados. */
    @PostMapping("/employees")
    public ResponseEntity<UserResponse> createEmployee(@Valid @RequestBody CreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userHandler.createEmployee(request));
    }

    /** Registro público de clientes. */
    @PostMapping("/clients")
    public ResponseEntity<UserResponse> createClient(@Valid @RequestBody CreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userHandler.createClient(request));
    }

    /** Consulta de un usuario (la usará el microservicio plazoleta para validar roles). */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(userHandler.getById(id));
    }
}
