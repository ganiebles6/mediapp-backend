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
import com.demo.mitocode.model.Medico;
import com.demo.mitocode.service.IMedicoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medico")
public class MedicoController {

	@Autowired
	IMedicoService service;

	@GetMapping("/getAll")
	public ResponseEntity<List<Medico>> getAll() throws Exception {
		List<Medico> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<Medico> save(@RequestBody Medico medico) throws Exception {
		Medico nuevo = service.registrar(medico);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<Medico> getById(@PathVariable Integer id) throws Exception {
		Medico medico = service.listarPorId(id);

		if (medico == null) {
			throw new ModelNotFoundException("medico no encontrado: " + id);
		}
		return new ResponseEntity<>(medico, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		Medico medico = new Medico();
		medico = service.listarPorId(id);
		if (medico.getIdMedico() == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		service.eliminar(medico);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/modify/{id}")
	public ResponseEntity<Medico> modificar(@Valid @RequestBody Medico medico, @PathVariable Integer id)
			throws Exception {
		Medico existenteMedico = service.listarPorId(id);

		if (existenteMedico == null) {
			return new ResponseEntity<Medico>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(medico, existenteMedico);

		service.registrar(existenteMedico);
		return ResponseEntity.ok(existenteMedico);
	}

	private void copiarDatos(Medico origen, Medico destino) {
		destino.setNombres(origen.getNombres());
		destino.setApellidos(origen.getApellidos());
		destino.setDocumento(destino.getDocumento());
		destino.setFotoUrl(origen.getFotoUrl());
		destino.setEstado(origen.isEstado());
	}
}
