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
import com.demo.mitocode.model.Examen;
import com.demo.mitocode.service.IExamenService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/examen")
public class ExamenController {

	@Autowired
	private IExamenService service;
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Examen>> getAll() throws Exception {
		List<Examen> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<Examen> save(@RequestBody Examen examen) throws Exception {
		Examen nuevo = service.registrar(examen);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<Examen> getById(@PathVariable Integer id) throws Exception {
		Examen examen = service.listarPorId(id);

		if (examen == null) {
			throw new ModelNotFoundException("examen no encontrado: " + id);
		}
		return new ResponseEntity<>(examen, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		Examen examen = new Examen();
		examen = service.listarPorId(id);
		if (examen == null) {
			throw new ModelNotFoundException("examen no encontrado: " + id);
		}

		service.eliminar(examen);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/modify/{id}")
	public ResponseEntity<Examen> modificar(@Valid @RequestBody Examen examen, @PathVariable Integer id)
			throws Exception {
		Examen existenteExamen = service.listarPorId(id);

		if (existenteExamen == null) {
			return new ResponseEntity<Examen>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(examen, existenteExamen);

		service.registrar(existenteExamen);
		return ResponseEntity.ok(existenteExamen);
	}

	private void copiarDatos(Examen origen, Examen destino) {
		destino.setNombre(origen.getNombre());
		destino.setDescripcion(origen.getDescripcion());
	}
}
