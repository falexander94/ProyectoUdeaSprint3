package com.udea.TurnosVigilancia.repository;

import com.udea.TurnosVigilancia.entity.Turno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TurnoRepository extends JpaRepository<Turno, Integer> {
    List<Turno> findByVigilanteId(Integer vigilanteId);
    List<Turno> findByFecha(LocalDate fecha);
    List<Turno> findByEstado(String estado);
}
