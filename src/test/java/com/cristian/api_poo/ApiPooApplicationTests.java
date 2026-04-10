package com.cristian.api_poo;

import com.cristian.api_poo.model.Estudiante;
import com.cristian.api_poo.model.Evaluacion;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiPooApplicationTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void testListarEstudiantes() {
		ResponseEntity<Estudiante[]> response = restTemplate.getForEntity("/api/estudiantes", Estudiante[].class);
		assertEquals(200, response.getStatusCode().value());
		assertTrue(response.getBody().length >= 2); // Juan y María creados por DataInitializer
	}

	@Test
	void testEvaluarEstudiante() {
		Map<String, Object> request = new HashMap<>();
		request.put("codigoEstudiante", "EST-001");
		request.put("nota", 8.5);

		ResponseEntity<Evaluacion> response = restTemplate.postForEntity("/api/evaluaciones", request, Evaluacion.class);

		assertEquals(200, response.getStatusCode().value());
		assertEquals(8.5, response.getBody().getNota());
		assertEquals("Juan Pérez", response.getBody().getEstudiante().getNombre());
	}

	@Test
	void testAprobarSolicitudAdmin() {
		Map<String, String> request = new HashMap<>();
		request.put("codigoSolicitud", "SOL-TEST-99");

		ResponseEntity<String> response = restTemplate.postForEntity("/api/aprobaciones", request, String.class);

		assertEquals(200, response.getStatusCode().value());
		assertTrue(response.getBody().contains("procesada correctamente"));
	}
}
