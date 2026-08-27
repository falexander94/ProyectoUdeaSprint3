package com.udea.TurnosVigilancia.controllers;

import com.udea.TurnosVigilancia.entity.Vigilante;
import com.udea.TurnosVigilancia.services.VigilanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class VigilanteController {

    @Autowired
    private VigilanteService vigilanteService;

    @PostMapping("/addVigilante")
    public RedirectView saveVigilante(@ModelAttribute Vigilante vigilante, Model model) {
        vigilanteService.saveVigilante(vigilante);
        return new RedirectView("/Vigilants");
    }

    @DeleteMapping("/Vigilant/{id}")
    public RedirectView deleteVigilante(@PathVariable Integer id) {
        vigilanteService.deleteVigilante(id);
        return new RedirectView("/Vigilants");
    }

    @PatchMapping("/Vigilant/{id}")
    public RedirectView updateVigilanteDisponible(@PathVariable("id") Integer id) {
        vigilanteService.markVigilanteDisponible(id);
        return new RedirectView("/Vigilants");
    }

    @PostMapping("/Vigilante/update")
    public RedirectView updateVigilante(@ModelAttribute Vigilante vigilante) {
        vigilanteService.updateVigilante(vigilante);
        return new RedirectView("/Vigilants");
    }
}
