package com.cristian.api_poo.model;

import jakarta.persistence.Entity;

@Entity
public class Administrador extends Persona implements Aprobador {
    
    private String area;

    public Administrador() {}

    public Administrador(String nombre, String correo, String area) {
        super(nombre, correo);
        this.area = area;
    }

    @Override
    public void aprobarSolicitud(String codigoSolicitud) {
        System.out.println("Administrador " + getNombre() + " de " + area + " aprobando solicitud " + codigoSolicitud);
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("[Notificación Administrador " + getNombre() + "]: " + mensaje);
    }

    // Getters y Setters
    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
