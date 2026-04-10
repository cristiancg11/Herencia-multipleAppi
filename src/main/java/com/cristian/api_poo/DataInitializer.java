package com.cristian.api_poo;

import com.cristian.api_poo.model.Estudiante;
import com.cristian.api_poo.model.Profesor;
import com.cristian.api_poo.repository.EstudianteRepository;
import com.cristian.api_poo.repository.ProfesorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(EstudianteRepository estudianteRepo, ProfesorRepository profesorRepo) {
        return args -> {
            // Crear estudiantes iniciales
            estudianteRepo.save(new Estudiante("Juan Pérez", "juan@mail.com", "EST-001"));
            estudianteRepo.save(new Estudiante("María López", "maria@mail.com", "EST-002"));
            
            // Crear profesor inicial
            profesorRepo.save(new Profesor("Dr. Smith", "smith@mail.com", "Matemáticas"));
        };
    }
}
