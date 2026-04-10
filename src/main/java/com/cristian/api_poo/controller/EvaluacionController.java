package com.cristian.api_poo.controller;

import com.cristian.api_poo.model.Evaluacion;
import com.cristian.api_poo.service.EvaluacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService service;

    public EvaluacionController(EvaluacionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Evaluacion> evaluar(@RequestBody Map<String, Object> body) {
        String codigoEstudiante = (String) body.get("codigoEstudiante");
        double nota = Double.parseDouble(body.get("nota").toString());
        return ResponseEntity.ok(service.evaluarEstudiante(codigoEstudiante, nota));
    }

    @GetMapping
    public ResponseEntity<List<Evaluacion>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }
}
