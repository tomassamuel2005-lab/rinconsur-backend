package com.duoc.rinconsur_backend.service;

import com.duoc.rinconsur_backend.model.User;
import com.duoc.rinconsur_backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthService authService;

    @Test
    void login_validCredentials_returnsUser() {
        User user = new User(1L, "Operador", "operador@rinconsur.cl", "123456", null);
        when(userRepository.findByCorreoAndContrasena("operador@rinconsur.cl", "123456"))
                .thenReturn(Optional.of(user));

        Optional<User> result = authService.login("operador@rinconsur.cl", "123456");

        assertTrue(result.isPresent());
        assertEquals("Operador", result.get().getNombre());
    }

    @Test
    void register_duplicateEmail_throwsException() {
        User existing = new User(1L, "Operador", "operador@rinconsur.cl", "123456", null);
        when(userRepository.findByCorreo("operador@rinconsur.cl")).thenReturn(Optional.of(existing));

        User newUser = new User(null, "Nuevo", "operador@rinconsur.cl", "abcdef", null);

        assertThrows(IllegalArgumentException.class, () -> authService.register(newUser));
        verify(userRepository, never()).save(any());
    }

    @Test
    void updateProfile_validUser_updatesNameAndPhoto() {
        User existing = new User(1L, "Operador", "operador@rinconsur.cl", "123456", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User updated = authService.updateProfile(1L, "Tomás Huerao", "content://foto.jpg");

        assertEquals("Tomás Huerao", updated.getNombre());
        assertEquals("content://foto.jpg", updated.getPhotoUri());
    }
}