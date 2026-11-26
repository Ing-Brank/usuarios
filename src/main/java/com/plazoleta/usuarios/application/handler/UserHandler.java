package com.plazoleta.usuarios.application.handler;

import com.plazoleta.usuarios.application.dto.CreateUserRequest;
import com.plazoleta.usuarios.application.dto.UserResponse;
import com.plazoleta.usuarios.domain.api.IUserServicePort;
import com.plazoleta.usuarios.domain.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserHandler {

    private final IUserServicePort userServicePort;

    public UserHandler(IUserServicePort userServicePort) {
        this.userServicePort = userServicePort;
    }

    public UserResponse createOwner(CreateUserRequest request) {
        return toResponse(userServicePort.createOwner(toDomain(request)));
    }

    public UserResponse createEmployee(CreateUserRequest request) {
        return toResponse(userServicePort.createEmployee(toDomain(request)));
    }

    public UserResponse createClient(CreateUserRequest request) {
        return toResponse(userServicePort.createClient(toDomain(request)));
    }

    public UserResponse getById(Long id) {
        return toResponse(userServicePort.getById(id));
    }

    private User toDomain(CreateUserRequest r) {
        return new User(null, r.name(), r.lastName(), r.document(), r.phone(),
                r.birthDate(), r.email(), r.password(), null);
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(u.id(), u.name(), u.lastName(), u.document(), u.phone(),
                u.birthDate(), u.email(), u.role());
    }
}
