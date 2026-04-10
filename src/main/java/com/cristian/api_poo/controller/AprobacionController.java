package com.cristian.api_poo.controller;

import com.cristian.api_poo.service.AdministradorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/aprobaciones")
public class AprobacionController {

    private final AdministradorService service;

    public AprobacionController(AdministradorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> aprobar(@RequestBody Map<String, String> body) {
        String codigoSolicitud = body.get("codigoSolicitud");
        return ResponseEntity.ok(service.aprobarSolicitud(codigoSolicitud));
    }
}
