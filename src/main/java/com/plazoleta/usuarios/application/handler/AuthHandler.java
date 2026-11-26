package com.plazoleta.usuarios.application.handler;

import com.plazoleta.usuarios.application.dto.LoginRequest;
import com.plazoleta.usuarios.application.dto.LoginResponse;
import com.plazoleta.usuarios.domain.api.IAuthServicePort;
import com.plazoleta.usuarios.domain.model.AuthResult;
import org.springframework.stereotype.Service;

@Service
public class AuthHandler {

    private final IAuthServicePort authServicePort;

    public AuthHandler(IAuthServicePort authServicePort) {
        this.authServicePort = authServicePort;
    }

    public LoginResponse login(LoginRequest request) {
        AuthResult result = authServicePort.login(request.email(), request.password());
        return new LoginResponse(result.token(), result.role());
    }
}
