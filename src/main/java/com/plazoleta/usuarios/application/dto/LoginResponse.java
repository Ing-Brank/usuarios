package com.plazoleta.usuarios.application.dto;

import com.plazoleta.usuarios.domain.model.Role;

public record LoginResponse(String token, Role role) {
}
