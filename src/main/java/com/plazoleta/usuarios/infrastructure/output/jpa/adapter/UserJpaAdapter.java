package com.plazoleta.usuarios.infrastructure.output.jpa.adapter;

import com.plazoleta.usuarios.domain.model.User;
import com.plazoleta.usuarios.domain.spi.IUserPersistencePort;
import com.plazoleta.usuarios.infrastructure.output.jpa.entity.UserEntity;
import com.plazoleta.usuarios.infrastructure.output.jpa.repository.IUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserJpaAdapter implements IUserPersistencePort {

    private final IUserRepository repository;

    public UserJpaAdapter(IUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        return toDomain(repository.save(toEntity(user)));
    }

    @Override
    public Optional<User> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByDocument(String document) {
        return repository.existsByDocument(document);
    }

    private UserEntity toEntity(User u) {
        UserEntity e = new UserEntity();
        e.setId(u.id());
        e.setName(u.name());
        e.setLastName(u.lastName());
        e.setDocument(u.document());
        e.setPhone(u.phone());
        e.setBirthDate(u.birthDate());
        e.setEmail(u.email());
        e.setPassword(u.password());
        e.setRole(u.role());
        return e;
    }

    private User toDomain(UserEntity e) {
        return new User(e.getId(), e.getName(), e.getLastName(), e.getDocument(), e.getPhone(),
                e.getBirthDate(), e.getEmail(), e.getPassword(), e.getRole());
    }
}
