package com.plazoleta.usuarios.domain.usecase;

import com.plazoleta.usuarios.domain.api.IUserServicePort;
import com.plazoleta.usuarios.domain.exception.DomainException;
import com.plazoleta.usuarios.domain.exception.UserAlreadyExistsException;
import com.plazoleta.usuarios.domain.exception.UserNotFoundException;
import com.plazoleta.usuarios.domain.model.Role;
import com.plazoleta.usuarios.domain.model.User;
import com.plazoleta.usuarios.domain.spi.IPasswordEncoderPort;
import com.plazoleta.usuarios.domain.spi.IUserPersistencePort;

import java.time.LocalDate;
import java.time.Period;

public class UserUseCase implements IUserServicePort {

    private static final int ADULT_AGE = 18;

    private final IUserPersistencePort persistencePort;
    private final IPasswordEncoderPort passwordEncoderPort;

    public UserUseCase(IUserPersistencePort persistencePort, IPasswordEncoderPort passwordEncoderPort) {
        this.persistencePort = persistencePort;
        this.passwordEncoderPort = passwordEncoderPort;
    }

    @Override
    public User createOwner(User user) {
        if (!isAdult(user.birthDate())) {
            throw new DomainException("El propietario debe ser mayor de edad");
        }
        return register(user, Role.PROPIETARIO);
    }

    @Override
    public User createEmployee(User user) {
        return register(user, Role.EMPLEADO);
    }

    @Override
    public User createClient(User user) {
        return register(user, Role.CLIENTE);
    }

    @Override
    public User getById(Long id) {
        return persistencePort.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No existe un usuario con id " + id));
    }

    private User register(User user, Role role) {
        if (persistencePort.existsByEmail(user.email())) {
            throw new UserAlreadyExistsException("Ya existe un usuario con ese correo");
        }
        if (persistencePort.existsByDocument(user.document())) {
            throw new UserAlreadyExistsException("Ya existe un usuario con ese documento");
        }
        User toSave = user
                .withRole(role)
                .withPassword(passwordEncoderPort.encode(user.password()));
        return persistencePort.save(toSave);
    }

    private boolean isAdult(LocalDate birthDate) {
        return birthDate != null && Period.between(birthDate, LocalDate.now()).getYears() >= ADULT_AGE;
    }
}
