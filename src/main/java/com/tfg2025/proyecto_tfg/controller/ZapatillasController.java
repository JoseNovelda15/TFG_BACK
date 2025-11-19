package com.tfg2025.proyecto_tfg.controller;

import com.tfg2025.proyecto_tfg.model.Zapatilla;
import com.tfg2025.proyecto_tfg.repository.ZapatillaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/zapatillas")
@CrossOrigin(origins = "*")
public class ZapatillasController {

    private final ZapatillaRepository zapatillaRepository;

    public ZapatillasController(ZapatillaRepository zapatillaRepository) {
        this.zapatillaRepository = zapatillaRepository;
    }

    // Obtener todas las zapatillas
    @GetMapping
    public List<Zapatilla> listar() {
        return zapatillaRepository.findAll();
    }

    // Obtener una zapatilla por ID
    @GetMapping("/{id}")
    public ResponseEntity<Zapatilla> obtenerPorId(@PathVariable Long id) {
        return zapatillaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nueva zapatilla
    @PostMapping
    public ResponseEntity<Zapatilla> crear(@RequestBody Zapatilla zapatilla) {
        try {
            Zapatilla nueva = zapatillaRepository.save(zapatilla);
            return ResponseEntity.ok(nueva);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Eliminar una zapatilla
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!zapatillaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        zapatillaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
