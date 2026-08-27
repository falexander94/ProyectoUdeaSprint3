package com.udea.TurnosVigilancia.services;

import com.udea.TurnosVigilancia.entity.Turno;
import com.udea.TurnosVigilancia.repository.TurnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TurnoService {

    @Autowired
    private TurnoRepository turnoRepository;

    public List<Turno> getAllTurnos() {
        return turnoRepository.findAll();
    }

    public Turno getTurnoById(Integer id) {
        return turnoRepository.findById(id).orElse(null);
    }

    public List<Turno> getTurnosByVigilanteId(Integer vigilanteId) {
        return turnoRepository.findByVigilanteId(vigilanteId);
    }

    public List<Turno> getTurnosByFecha(LocalDate fecha) {
        return turnoRepository.findByFecha(fecha);
    }

    public List<Turno> getTurnosByEstado(String estado) {
        return turnoRepository.findByEstado(estado);
    }

    public Turno saveTurno(Turno turno) {
        return turnoRepository.save(turno);
    }

    public Turno updateTurno(Turno turno) {
        Turno existingTurno = turnoRepository.findById(turno.getId()).orElse(null);
        if (existingTurno != null) {
            existingTurno.setFecha(turno.getFecha());
            existingTurno.setHoraInicio(turno.getHoraInicio());
            existingTurno.setHoraFin(turno.getHoraFin());
            existingTurno.setTipoTurno(turno.getTipoTurno());
            existingTurno.setEstado(turno.getEstado());
            existingTurno.setPuestoVigilancia(turno.getPuestoVigilancia());
            existingTurno.setObservaciones(turno.getObservaciones());
            if (turno.getVigilante() != null) {
                existingTurno.setVigilante(turno.getVigilante());
            }
            return turnoRepository.save(existingTurno);
        }
        return null;
    }

    public boolean cambiarEstadoTurno(Integer id, String nuevoEstado) {
        Turno turno = turnoRepository.findById(id).orElse(null);
        if (turno != null) {
            turno.setEstado(nuevoEstado);
            turnoRepository.save(turno);
            return true;
        }
        return false;
    }

    public String deleteTurno(Integer id) {
        turnoRepository.deleteById(id);
        return "Turno con ID " + id + " eliminado con éxito";
    }
}
