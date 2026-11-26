package com.plazoleta.usuarios.infrastructure.config;

import com.plazoleta.usuarios.domain.model.Role;
import com.plazoleta.usuarios.domain.model.User;
import com.plazoleta.usuarios.domain.spi.IPasswordEncoderPort;
import com.plazoleta.usuarios.domain.spi.IUserPersistencePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/** Crea el usuario ADMIN inicial si no existe (el reto no tiene endpoint para crear administradores). */
@Component
public class AdminInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminInitializer.class);

    private final IUserPersistencePort persistencePort;
    private final IPasswordEncoderPort passwordEncoderPort;

    private final String name;
    private final String lastName;
    private final String document;
    private final String phone;
    private final LocalDate birthDate;
    private final String email;
    private final String password;

    public AdminInitializer(IUserPersistencePort persistencePort,
                            IPasswordEncoderPort passwordEncoderPort,
                            @Value("${app.admin.name}") String name,
                            @Value("${app.admin.last-name}") String lastName,
                            @Value("${app.admin.document}") String document,
                            @Value("${app.admin.phone}") String phone,
                            @Value("${app.admin.birth-date}") LocalDate birthDate,
                            @Value("${app.admin.email}") String email,
                            @Value("${app.admin.password}") String password) {
        this.persistencePort = persistencePort;
        this.passwordEncoderPort = passwordEncoderPort;
        this.name = name;
        this.lastName = lastName;
        this.document = document;
        this.phone = phone;
        this.birthDate = birthDate;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (persistencePort.existsByEmail(email)) {
            return;
        }
        persistencePort.save(new User(null, name, lastName, document, phone, birthDate,
                email, passwordEncoderPort.encode(password), Role.ADMIN));
        log.info("Usuario administrador inicial creado: {}", email);
    }
}
