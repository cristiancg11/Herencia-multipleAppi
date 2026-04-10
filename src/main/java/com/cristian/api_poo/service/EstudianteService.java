package com.cristian.api_poo.service;

import com.cristian.api_poo.model.Estudiante;
import com.cristian.api_poo.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    private final EstudianteRepository repository;

    public EstudianteService(EstudianteRepository repository) {
        this.repository = repository;
    }

    public List<Estudiante> listarTodos() {
        return repository.findAll();
    }

    public Optional<Estudiante> buscarPorCodigo(String codigo) {
        return repository.findByCodigo(codigo);
    }

    public Estudiante guardar(Estudiante estudiante) {
        return repository.save(estudiante);
    }
}
