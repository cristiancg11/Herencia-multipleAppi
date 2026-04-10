package com.cristian.api_poo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Profesor extends Persona implements Evaluador {
    
    private String especialidad;

    @OneToMany(mappedBy = "profesor")
    @JsonIgnore
    private List<Evaluacion> evaluacionesRealizadas = new ArrayList<>();

    public Profesor() {}

    public Profesor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        this.especialidad = especialidad;
    }

    @Override
    public Evaluacion evaluarEstudiante(Estudiante estudiante, double nota) {
        System.out.println("Profesor " + getNombre() + " de " + especialidad + " evaluando a " + estudiante.getNombre());
        Evaluacion evaluacion = new Evaluacion(estudiante, this, nota);
        estudiante.setNota(nota); // Actualizar nota actual
        return evaluacion;
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("[Notificación Profesor " + getNombre() + "]: " + mensaje);
    }

    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public List<Evaluacion> getEvaluacionesRealizadas() {
        return evaluacionesRealizadas;
    }

    public void setEvaluacionesRealizadas(List<Evaluacion> evaluacionesRealizadas) {
        this.evaluacionesRealizadas = evaluacionesRealizadas;
    }
}
