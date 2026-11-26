package com.plazoleta.usuarios.domain.spi;

import com.plazoleta.usuarios.domain.model.User;

import java.util.Optional;

public interface IUserPersistencePort {

    User save(User user);

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByDocument(String document);
}
