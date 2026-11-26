package com.plazoleta.usuarios.infrastructure.config;

import com.plazoleta.usuarios.domain.api.IAuthServicePort;
import com.plazoleta.usuarios.domain.api.IUserServicePort;
import com.plazoleta.usuarios.domain.spi.IPasswordEncoderPort;
import com.plazoleta.usuarios.domain.spi.ITokenPort;
import com.plazoleta.usuarios.domain.spi.IUserPersistencePort;
import com.plazoleta.usuarios.domain.usecase.AuthUseCase;
import com.plazoleta.usuarios.domain.usecase.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public IUserServicePort userServicePort(IUserPersistencePort persistencePort,
                                            IPasswordEncoderPort passwordEncoderPort) {
        return new UserUseCase(persistencePort, passwordEncoderPort);
    }

    @Bean
    public IAuthServicePort authServicePort(IUserPersistencePort persistencePort,
                                            IPasswordEncoderPort passwordEncoderPort,
                                            ITokenPort tokenPort) {
        return new AuthUseCase(persistencePort, passwordEncoderPort, tokenPort);
    }
}
