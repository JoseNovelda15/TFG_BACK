package com.tfg2025.proyecto_tfg.controller;

import com.tfg2025.proyecto_tfg.model.Usuario;
import com.tfg2025.proyecto_tfg.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }

    // ⭐ LOGIN REAL
    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody Usuario datosLogin) {

        Usuario usuario = usuarioRepository.findByEmail(datosLogin.getEmail());

        if (usuario != null && usuario.getPassword().equals(datosLogin.getPassword())) {
            return ResponseEntity.ok(usuario); // LOGIN OK
        }

        return ResponseEntity.status(401).build(); // ERROR
    }
}
