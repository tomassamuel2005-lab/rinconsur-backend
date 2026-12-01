package com.duoc.rinconsur_backend.repository;

import com.duoc.rinconsur_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCorreoAndContrasena(String correo, String contrasena);
    Optional<User> findByCorreo(String correo);
}