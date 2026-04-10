package com.cristian.api_poo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Estudiante extends Persona {
    
    private String codigo;
    private double nota;

    @OneToMany(mappedBy = "estudiante")
    @JsonIgnore
    private List<Evaluacion> evaluaciones = new ArrayList<>();

    public Estudiante() {}

    public Estudiante(String nombre, String correo, String codigo) {
        super(nombre, correo);
        this.codigo = codigo;
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("[Notificación Estudiante " + getNombre() + " (" + codigo + ")]: " + mensaje);
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public List<Evaluacion> getEvaluaciones() {
        return evaluaciones;
    }

    public void setEvaluaciones(List<Evaluacion> evaluaciones) {
        this.evaluaciones = evaluaciones;
    }
}
