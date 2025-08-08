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
import com.demo.mitocode.model.Especialidad;
import com.demo.mitocode.service.IEspecialidadService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/especialidad")
public class EspecialidadController {

	@Autowired
	private IEspecialidadService service;
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Especialidad>> getAll() throws Exception {
		List<Especialidad> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<Especialidad> save(@RequestBody Especialidad especialidad) throws Exception {
		Especialidad nuevo = service.registrar(especialidad);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<Especialidad> getById(@PathVariable Integer id) throws Exception {
		Especialidad especialidad = service.listarPorId(id);

		if (especialidad == null) {
			throw new ModelNotFoundException("especialidad no encontrado: " + id);
		}
		return new ResponseEntity<>(especialidad, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		Especialidad especialidad = new Especialidad();
		especialidad = service.listarPorId(id);
		if (especialidad == null) {
			throw new ModelNotFoundException("especialidad no encontrado: " + id);
		}

		service.eliminar(especialidad);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/modify/{id}")
	public ResponseEntity<Especialidad> modificar(@Valid @RequestBody Especialidad especialidad, @PathVariable Integer id)
			throws Exception {
		Especialidad existenteEspecialidad = service.listarPorId(id);

		if (existenteEspecialidad == null) {
			return new ResponseEntity<Especialidad>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(especialidad, existenteEspecialidad);

		service.registrar(existenteEspecialidad);
		return ResponseEntity.ok(existenteEspecialidad);
	}

	private void copiarDatos(Especialidad origen, Especialidad destino) {
		destino.setNombre(origen.getNombre());
		destino.setDescripcion(origen.getDescripcion());
	}
}
