package com.tfg2025.proyecto_tfg.service;

import com.tfg2025.proyecto_tfg.model.Usuario;
import com.tfg2025.proyecto_tfg.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Buscar un usuario por email (para login y registro)
    public Usuario findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // Guardar usuario en la base de datos
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}
