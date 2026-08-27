package com.udea.TurnosVigilancia.repository;

import com.udea.TurnosVigilancia.entity.Vigilante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VigilanteRepository extends JpaRepository<Vigilante, Integer> {
    List<Vigilante> findByDisponible(boolean disponible);
    List<Vigilante> findByCompany(String company);
    Optional<Vigilante> findByCedula(String cedula);
}
