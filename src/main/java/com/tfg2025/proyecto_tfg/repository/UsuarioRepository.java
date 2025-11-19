package com.tfg2025.proyecto_tfg.repository;

import com.tfg2025.proyecto_tfg.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByEmail(String email);
}
