package com.plazoleta.usuarios.domain.api;

import com.plazoleta.usuarios.domain.model.AuthResult;

public interface IAuthServicePort {

    AuthResult login(String email, String password);
}
