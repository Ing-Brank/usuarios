package com.plazoleta.usuarios.domain.usecase;

import com.plazoleta.usuarios.domain.api.IAuthServicePort;
import com.plazoleta.usuarios.domain.exception.InvalidCredentialsException;
import com.plazoleta.usuarios.domain.model.AuthResult;
import com.plazoleta.usuarios.domain.model.User;
import com.plazoleta.usuarios.domain.spi.IPasswordEncoderPort;
import com.plazoleta.usuarios.domain.spi.ITokenPort;
import com.plazoleta.usuarios.domain.spi.IUserPersistencePort;

public class AuthUseCase implements IAuthServicePort {

    private final IUserPersistencePort persistencePort;
    private final IPasswordEncoderPort passwordEncoderPort;
    private final ITokenPort tokenPort;

    public AuthUseCase(IUserPersistencePort persistencePort,
                       IPasswordEncoderPort passwordEncoderPort,
                       ITokenPort tokenPort) {
        this.persistencePort = persistencePort;
        this.passwordEncoderPort = passwordEncoderPort;
        this.tokenPort = tokenPort;
    }

    @Override
    public AuthResult login(String email, String password) {
        User user = persistencePort.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoderPort.matches(password, user.password())) {
            throw new InvalidCredentialsException();
        }
        return new AuthResult(tokenPort.generate(user), user.role());
    }
}
