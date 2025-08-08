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

import com.demo.mitocode.model.TipoDocumento;
import com.demo.mitocode.service.ITipoDocumentoService;

@RestController
@RequestMapping("/api/tipoDocumento")
public class TipoDocumentoController {

	@Autowired
	private ITipoDocumentoService service;

	@GetMapping("/getAll")
	public ResponseEntity<List<TipoDocumento>> getAll() throws Exception {
		List<TipoDocumento> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}

	@PostMapping("/save")
	public ResponseEntity<TipoDocumento> save(@RequestBody TipoDocumento tipoDocumento) throws Exception {
		TipoDocumento nuevo = service.registrar(tipoDocumento);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

	@GetMapping("/getById/{id}")
	public ResponseEntity<TipoDocumento> getById(@PathVariable Integer id) throws Exception {
		TipoDocumento tipoDocumento = service.listarPorId(id);
		return new ResponseEntity<>(tipoDocumento, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		TipoDocumento tipoDocumento = new TipoDocumento();
		tipoDocumento = service.listarPorId(id);
		if (tipoDocumento.getIdTipoDocumento() == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		service.eliminar(tipoDocumento);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/modify/{id}")
	public ResponseEntity<TipoDocumento> modificar(@PathVariable Integer id, @RequestBody TipoDocumento tipoDocumento)
			throws Exception {
		TipoDocumento existeTipoDoc = service.listarPorId(id);

		if (existeTipoDoc.getIdTipoDocumento() == null) {
			return new ResponseEntity<TipoDocumento>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(tipoDocumento, existeTipoDoc);

		service.registrar(existeTipoDoc);
		return ResponseEntity.ok(existeTipoDoc);
	}

	private void copiarDatos(TipoDocumento origen, TipoDocumento destino) throws Exception {
		destino.setNombre(origen.getNombre());
		destino.setDescripcion(origen.getDescripcion());

	}

}