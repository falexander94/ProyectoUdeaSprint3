package com.udea.TurnosVigilancia.controllers;

import com.udea.TurnosVigilancia.entity.Vigilante;
import com.udea.TurnosVigilancia.services.VigilanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vigilantes")
public class VigilanteRestController {

    @Autowired
    private VigilanteService vigilanteService;

    @GetMapping
    public List<Vigilante> getAllVigilantes() {
        return vigilanteService.getVigilante();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vigilante> getVigilanteById(@PathVariable Integer id) {
        Vigilante vigilante = vigilanteService.getVigilanteById(id);
        if (vigilante != null) {
            return ResponseEntity.ok(vigilante);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/disponibles")
    public List<Vigilante> getVigilantesDisponibles() {
        return vigilanteService.getVigilantesDisponibles();
    }

    @PostMapping
    public ResponseEntity<Vigilante> createVigilante(@RequestBody Vigilante vigilante) {
        Vigilante saved = vigilanteService.saveVigilante(vigilante);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vigilante> updateVigilante(@PathVariable Integer id, @RequestBody Vigilante vigilante) {
        vigilante.setId(id);
        Vigilante updated = vigilanteService.updateVigilante(vigilante);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVigilante(@PathVariable Integer id) {
        String msg = vigilanteService.deleteVigilante(id);
        return ResponseEntity.ok(msg);
    }
}
