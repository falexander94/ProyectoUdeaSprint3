package com.udea.TurnosVigilancia.services;

import com.udea.TurnosVigilancia.entity.Vigilante;
import com.udea.TurnosVigilancia.repository.VigilanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VigilanteService {

    @Autowired
    private VigilanteRepository vigilanterepository;

    public List<Vigilante> getVigilante() {
        return vigilanterepository.findAll();
    }

    public Vigilante getVigilanteById(Integer id) {
        return vigilanterepository.findById(id).orElse(null);
    }

    public Optional<Vigilante> getVigilanteByCedula(String cedula) {
        return vigilanterepository.findByCedula(cedula);
    }

    public List<Vigilante> getVigilantesDisponibles() {
        return vigilanterepository.findByDisponible(true);
    }

    public List<Vigilante> getVigilantesPorEmpresa(String company) {
        return vigilanterepository.findByCompany(company);
    }

    public Vigilante saveVigilante(Vigilante vigilante) {
        return vigilanterepository.save(vigilante);
    }

    public List<Vigilante> saveVigilants(List<Vigilante> vigilantes) {
        return vigilanterepository.saveAll(vigilantes);
    }

    public Vigilante updateVigilante(Vigilante vigilante) {
        Vigilante existingVigilante = vigilanterepository.findById(vigilante.getId()).orElse(null);
        if (existingVigilante != null) {
            existingVigilante.setName(vigilante.getName());
            existingVigilante.setApellido(vigilante.getApellido());
            existingVigilante.setCedula(vigilante.getCedula());
            existingVigilante.setEmail(vigilante.getEmail());
            existingVigilante.setAge(vigilante.getAge());
            existingVigilante.setCompany(vigilante.getCompany());
            existingVigilante.setDisponible(vigilante.isDisponible());
            existingVigilante.setPuestoVigilancia(vigilante.getPuestoVigilancia());
            existingVigilante.setTelefono(vigilante.getTelefono());
            existingVigilante.setDia(vigilante.getDia());
            existingVigilante.setHoras(vigilante.getHoras());
            return vigilanterepository.save(existingVigilante);
        }
        return null;
    }

    public String deleteVigilante(Integer id) {
        vigilanterepository.deleteById(id);
        return "Has eliminado al Vigilante con el ID: " + id;
    }

    public boolean markVigilanteDisponible(Integer id) {
        Vigilante vigilante = vigilanterepository.findById(id).orElse(null);
        if (vigilante != null) {
            vigilante.setDisponible(!vigilante.isDisponible());
            vigilanterepository.save(vigilante);
            return true;
        } else {
            return false;
        }
    }
}
