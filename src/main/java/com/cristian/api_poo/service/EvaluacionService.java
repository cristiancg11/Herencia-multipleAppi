package com.cristian.api_poo.service;

import com.cristian.api_poo.model.*;
import com.cristian.api_poo.repository.EstudianteRepository;
import com.cristian.api_poo.repository.EvaluacionRepository;
import com.cristian.api_poo.repository.ProfesorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;
    private final EstudianteRepository estudianteRepository;
    private final ProfesorRepository profesorRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository, 
                             EstudianteRepository estudianteRepository, 
                             ProfesorRepository profesorRepository) {
        this.evaluacionRepository = evaluacionRepository;
        this.estudianteRepository = estudianteRepository;
        this.profesorRepository = profesorRepository;
    }

    @Transactional
    public Evaluacion evaluarEstudiante(String codigoEstudiante, double nota) {
        // Buscar estudiante
        Estudiante estudiante = estudianteRepository.findByCodigo(codigoEstudiante)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con código: " + codigoEstudiante));

        // Obtener un profesor que actúa como Evaluador (Polimorfismo)
        Evaluador evaluador = profesorRepository.findAll().stream().findFirst()
                .orElseGet(() -> {
                    Profesor p = new Profesor("Dr. Smith", "smith@universidad.edu", "Matemáticas");
                    return profesorRepository.save(p);
                });

        // Aplicar lógica de negocio a través de la interfaz
        Evaluacion evaluacion = evaluador.evaluarEstudiante(estudiante, nota);
        
        // Guardar persistencia
        estudianteRepository.save(estudiante);
        Evaluacion guardada = evaluacionRepository.save(evaluacion);

        // Notificar (Polimorfismo con Persona/Notificable)
        if (evaluador instanceof Persona personaEvaluadora) {
            personaEvaluadora.enviarNotificacion("Has calificado al estudiante " + estudiante.getNombre() + " con " + nota);
        }
        estudiante.enviarNotificacion("Has recibido una nueva evaluación: " + nota);

        return guardada;
    }

    public List<Evaluacion> listarTodas() {
        return evaluacionRepository.findAll();
    }
}
