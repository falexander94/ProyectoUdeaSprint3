package com.udea.TurnosVigilancia.controllers;

import com.udea.TurnosVigilancia.entity.Turno;
import com.udea.TurnosVigilancia.services.TurnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turnos")
public class TurnoRestController {

    @Autowired
    private TurnoService turnoService;

    @GetMapping
    public List<Turno> getAllTurnos() {
        return turnoService.getAllTurnos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turno> getTurnoById(@PathVariable Integer id) {
        Turno turno = turnoService.getTurnoById(id);
        if (turno != null) {
            return ResponseEntity.ok(turno);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/vigilante/{vigilanteId}")
    public List<Turno> getTurnosByVigilante(@PathVariable Integer vigilanteId) {
        return turnoService.getTurnosByVigilanteId(vigilanteId);
    }

    @PostMapping
    public ResponseEntity<Turno> createTurno(@RequestBody Turno turno) {
        Turno saved = turnoService.saveTurno(turno);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Turno> updateTurno(@PathVariable Integer id, @RequestBody Turno turno) {
        turno.setId(id);
        Turno updated = turnoService.updateTurno(turno);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstado(@PathVariable Integer id, @RequestParam String estado) {
        boolean ok = turnoService.cambiarEstadoTurno(id, estado);
        if (ok) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTurno(@PathVariable Integer id) {
        String msg = turnoService.deleteTurno(id);
        return ResponseEntity.ok(msg);
    }
}
