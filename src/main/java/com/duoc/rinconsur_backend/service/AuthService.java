package com.duoc.rinconsur_backend.service;

import com.duoc.rinconsur_backend.model.User;
import com.duoc.rinconsur_backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> login(String correo, String contrasena) {
        return userRepository.findByCorreoAndContrasena(correo.trim(), contrasena);
    }

    public User register(User user) {
        if (userRepository.findByCorreo(user.getCorreo().trim()).isPresent()) {
            throw new IllegalArgumentException("El correo ya se encuentra registrado");
        }
        user.setCorreo(user.getCorreo().trim());
        user.setNombre(user.getNombre().trim());
        return userRepository.save(user);
    }

    public User updateProfile(Long id, String nombre, String photoUri) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        existing.setNombre(nombre.trim());
        if (photoUri != null) {
            existing.setPhotoUri(photoUri);
        }
        return userRepository.save(existing);
    }
}