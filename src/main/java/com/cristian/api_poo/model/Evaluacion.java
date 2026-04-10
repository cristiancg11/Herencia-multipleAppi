package com.cristian.api_poo.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
public class Evaluacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    @JsonIgnoreProperties("evaluaciones")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "profesor_id")
    @JsonIgnoreProperties("evaluacionesRealizadas")
    private Profesor profesor;

    private double nota;

    public Evaluacion() {}

    public Evaluacion(Estudiante estudiante, Profesor profesor, double nota) {
        this.estudiante = estudiante;
        this.profesor = profesor;
        this.nota = nota;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
