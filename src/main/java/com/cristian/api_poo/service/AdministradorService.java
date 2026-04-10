package com.cristian.api_poo.service;

import com.cristian.api_poo.model.Administrador;
import com.cristian.api_poo.model.Aprobador;
import com.cristian.api_poo.repository.AdministradorRepository;
import org.springframework.stereotype.Service;

@Service
public class AdministradorService {

    private final AdministradorRepository repository;

    public AdministradorService(AdministradorRepository repository) {
        this.repository = repository;
    }

    public String aprobarSolicitud(String codigoSolicitud) {
        // Obtener un administrador que actúa como Aprobador (Polimorfismo)
        Aprobador aprobador = repository.findAll().stream().findFirst()
                .orElseGet(() -> {
                    Administrador a = new Administrador("Admin Central", "admin@universidad.edu", "Dirección Académica");
                    return repository.save(a);
                });

        // Lógica a través de la interfaz
        aprobador.aprobarSolicitud(codigoSolicitud);
        
        // Notificar si es Notificable
        if (aprobador instanceof com.cristian.api_poo.model.Notificable notificable) {
            notificable.enviarNotificacion("La solicitud " + codigoSolicitud + " ha sido aprobada.");
        }

        return "Solicitud " + codigoSolicitud + " procesada correctamente.";
    }
}
