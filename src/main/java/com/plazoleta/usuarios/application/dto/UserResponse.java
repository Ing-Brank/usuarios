package com.plazoleta.usuarios.application.dto;

import com.plazoleta.usuarios.domain.model.Role;

import java.time.LocalDate;

public record UserResponse(
        Long id,
        String name,
        String lastName,
        String document,
        String phone,
        LocalDate birthDate,
        String email,
        Role role) {
}
