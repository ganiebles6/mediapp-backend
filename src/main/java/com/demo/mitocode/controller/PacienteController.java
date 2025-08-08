package com.demo.mitocode.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.mitocode.exception.ModelNotFoundException;
import com.demo.mitocode.model.Paciente;
import com.demo.mitocode.service.IPacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/paciente")
public class PacienteController {

	@Autowired
	private IPacienteService service;

	@GetMapping("/getAll")
	public ResponseEntity<List<Paciente>> getAll() throws Exception {
		List<Paciente> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<Paciente> save(@RequestBody Paciente paciente) throws Exception {
		Paciente nuevo = service.registrar(paciente);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<Paciente> getById(@PathVariable Integer id) throws Exception {
		Paciente paciente = service.listarPorId(id);

		if (paciente == null) {
			throw new ModelNotFoundException("Paciente no encontrado: " + id);
		}
		return new ResponseEntity<>(paciente, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		Paciente paciente = new Paciente();
		paciente = service.listarPorId(id);
		if (paciente.getIdPaciente() == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		service.eliminar(paciente);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/modify/{id}")
	public ResponseEntity<Paciente> modificar(@Valid @RequestBody Paciente paciente, @PathVariable Integer id)
			throws Exception {
		Paciente existentePaciente = service.listarPorId(id);

		if (existentePaciente == null) {
			return new ResponseEntity<Paciente>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(paciente, existentePaciente);

		service.registrar(existentePaciente);
		return ResponseEntity.ok(existentePaciente);
	}

	private void copiarDatos(Paciente origen, Paciente destino) {
		destino.setNombres(origen.getNombres());
		destino.setApellidos(origen.getApellidos());
		destino.setDocumento(destino.getDocumento());
		destino.setDireccion(origen.getDireccion());
		destino.setTelefono(origen.getTelefono());
		destino.setEmail(origen.getEmail());
		destino.setEstado(origen.isEstado());
	}

}
