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

import com.demo.mitocode.dto.ConsultaListaExamenDTO;
import com.demo.mitocode.exception.ModelNotFoundException;
import com.demo.mitocode.model.Consulta;
import com.demo.mitocode.service.IConsultaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/consulta")
public class ConsultaController {

	@Autowired
	private IConsultaService service;
	
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Consulta>> getAll() throws Exception {
		List<Consulta> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<Consulta> save(@RequestBody ConsultaListaExamenDTO consulta) throws Exception {
		Consulta nuevo = service.completarRegistroConsulta(consulta);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<Consulta> getById(@PathVariable Integer id) throws Exception {
		Consulta consulta = service.listarPorId(id);

		if (consulta == null) {
			throw new ModelNotFoundException("consulta no encontrado: " + id);
		}
		return new ResponseEntity<>(consulta, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		Consulta consulta = new Consulta();
		consulta = service.listarPorId(id);
		if (consulta == null) {
			throw new ModelNotFoundException("consulta no encontrado: " + id);
		}

		service.eliminar(consulta);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/modify/{id}")
	public ResponseEntity<Consulta> modificar(@Valid @RequestBody Consulta consulta, @PathVariable Integer id)
			throws Exception {
		Consulta existenteConsulta = service.listarPorId(id);

		if (existenteConsulta == null) {
			return new ResponseEntity<Consulta>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(consulta, existenteConsulta);

		service.registrar(existenteConsulta);
		return ResponseEntity.ok(existenteConsulta);
	}

	private void copiarDatos(Consulta origen, Consulta destino) {
		destino.setDetalleConsulta(origen.getDetalleConsulta());
		destino.setEspecialidad(origen.getEspecialidad());
		destino.setFecha(origen.getFecha());
		destino.setMedico(origen.getMedico());
		destino.setNumConsultorio(origen.getNumConsultorio());
		destino.setPaciente(origen.getPaciente());
	}
}
