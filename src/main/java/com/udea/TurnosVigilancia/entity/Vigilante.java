package com.udea.TurnosVigilancia.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Vigilantes")
public class Vigilante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String name;

    @Column
    private String apellido;

    @Column(unique = true)
    private String cedula;

    @Column
    private String email;

    @Column
    private int age;

    @Column
    private String company;

    @Column
    private boolean disponible = true;

    @Column
    private String puestoVigilancia;

    @Column
    private int telefono;

    @Column
    private String dia;

    @Column
    private int horas;

    @OneToMany(mappedBy = "vigilante", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("vigilante")
    private List<Turno> turnos = new ArrayList<>();

    public Vigilante() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getPuestoVigilancia() {
        return puestoVigilancia;
    }

    public void setPuestoVigilancia(String puestoVigilancia) {
        this.puestoVigilancia = puestoVigilancia;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public List<Turno> getTurnos() {
        return turnos;
    }

    public void setTurnos(List<Turno> turnos) {
        this.turnos = turnos;
    }
}
