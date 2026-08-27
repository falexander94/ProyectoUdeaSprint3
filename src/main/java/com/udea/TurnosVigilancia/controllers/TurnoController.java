package com.udea.TurnosVigilancia.controllers;

import com.udea.TurnosVigilancia.entity.Turno;
import com.udea.TurnosVigilancia.services.TurnoService;
import com.udea.TurnosVigilancia.services.VigilanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class TurnoController {

    @Autowired
    private TurnoService turnoService;

    @Autowired
    private VigilanteService vigilanteService;

    @PostMapping("/turnos/add")
    public RedirectView saveTurno(@ModelAttribute Turno turno) {
        if (turno.getVigilante() != null && turno.getVigilante().getId() != null) {
            turno.setVigilante(vigilanteService.getVigilanteById(turno.getVigilante().getId()));
        }
        turnoService.saveTurno(turno);
        return new RedirectView("/turnos");
    }

    @PostMapping("/turnos/update")
    public RedirectView updateTurno(@ModelAttribute Turno turno) {
        turnoService.updateTurno(turno);
        return new RedirectView("/turnos");
    }

    @PostMapping("/turnos/estado/{id}")
    public RedirectView cambiarEstado(@PathVariable Integer id, @RequestParam String estado) {
        turnoService.cambiarEstadoTurno(id, estado);
        return new RedirectView("/turnos");
    }

    @DeleteMapping("/turnos/delete/{id}")
    public RedirectView deleteTurno(@PathVariable Integer id) {
        turnoService.deleteTurno(id);
        return new RedirectView("/turnos");
    }
}
