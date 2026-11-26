package com.plazoleta.usuarios.domain.model;

import java.time.LocalDate;

public record User(
        Long id,
        String name,
        String lastName,
        String document,
        String phone,
        LocalDate birthDate,
        String email,
        String password,
        Role role) {

    public User withId(Long newId) {
        return new User(newId, name, lastName, document, phone, birthDate, email, password, role);
    }

    public User withPassword(String newPassword) {
        return new User(id, name, lastName, document, phone, birthDate, email, newPassword, role);
    }

    public User withRole(Role newRole) {
        return new User(id, name, lastName, document, phone, birthDate, email, password, newRole);
    }
}
