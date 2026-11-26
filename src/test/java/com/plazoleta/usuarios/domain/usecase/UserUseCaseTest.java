package com.plazoleta.usuarios.domain.usecase;

import com.plazoleta.usuarios.domain.exception.DomainException;
import com.plazoleta.usuarios.domain.exception.UserAlreadyExistsException;
import com.plazoleta.usuarios.domain.model.Role;
import com.plazoleta.usuarios.domain.model.User;
import com.plazoleta.usuarios.domain.spi.IPasswordEncoderPort;
import com.plazoleta.usuarios.domain.spi.IUserPersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserUseCaseTest {

    @Mock
    private IUserPersistencePort persistencePort;

    @Mock
    private IPasswordEncoderPort passwordEncoderPort;

    @InjectMocks
    private UserUseCase useCase;

    private User userBornOn(LocalDate birthDate) {
        return new User(null, "Ana", "Pérez", "123456", "+573001112233",
                birthDate, "ana@correo.com", "Clave1234", null);
    }

    @Test
    void createOwner_ok_encodesPasswordAndAssignsRole() {
        when(persistencePort.existsByEmail("ana@correo.com")).thenReturn(false);
        when(persistencePort.existsByDocument("123456")).thenReturn(false);
        when(passwordEncoderPort.encode("Clave1234")).thenReturn("HASH");
        when(persistencePort.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User saved = useCase.createOwner(userBornOn(LocalDate.of(1990, 5, 20)));

        assertEquals(Role.PROPIETARIO, saved.role());
        assertEquals("HASH", saved.password());
    }

    @Test
    void createOwner_underage_throwsDomainException() {
        User minor = userBornOn(LocalDate.now().minusYears(17));

        assertThrows(DomainException.class, () -> useCase.createOwner(minor));
        verify(persistencePort, never()).save(any());
    }

    @Test
    void createEmployee_duplicatedEmail_throwsConflict() {
        when(persistencePort.existsByEmail("ana@correo.com")).thenReturn(true);

        assertThrows(UserAlreadyExistsException.class,
                () -> useCase.createEmployee(userBornOn(LocalDate.of(1995, 1, 1))));
        verify(persistencePort, never()).save(any());
    }

    @Test
    void createClient_ok_assignsClientRole() {
        when(persistencePort.existsByEmail("ana@correo.com")).thenReturn(false);
        when(persistencePort.existsByDocument("123456")).thenReturn(false);
        when(passwordEncoderPort.encode("Clave1234")).thenReturn("HASH");
        when(persistencePort.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User saved = useCase.createClient(userBornOn(LocalDate.of(2000, 1, 1)));

        assertEquals(Role.CLIENTE, saved.role());
    }
}
