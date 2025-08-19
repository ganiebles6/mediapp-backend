package com.demo.mitocode.controller;

import java.time.LocalDateTime;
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

import com.demo.mitocode.model.Menu;
import com.demo.mitocode.service.IMenuService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
	
	@Autowired
	private IMenuService service;
	
	@GetMapping("getAll")
	public ResponseEntity<List<Menu>> getAll() throws Exception {
		List<Menu> lista = service.listar();
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}
	
	
	@PostMapping("save")
	public ResponseEntity<Menu> save(@RequestBody Menu menu) throws Exception {
		Menu nuevo = service.registrar(menu);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}
	

	@DeleteMapping("delete/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id) throws Exception {

		Menu menu = new Menu();
		menu = service.listarPorId(id);
		if (menu.getIdMenu() == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		service.eliminar(menu);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/modify/{id}")
	public ResponseEntity<Menu> modificar(@Valid @RequestBody Menu menu, @PathVariable Integer id)
			throws Exception {
		Menu existenteMenu = service.listarPorId(id);

		if (existenteMenu == null) {
			return new ResponseEntity<Menu>(HttpStatus.NOT_FOUND);
		}

		// Actualizar campos
		copiarDatos(menu, existenteMenu);

		service.registrar(existenteMenu);
		return ResponseEntity.ok(existenteMenu);
	}

	private void copiarDatos(Menu origen, Menu destino) {
		destino.setNombre(origen.getNombre());
		destino.setDescripcion(origen.getDescripcion());
		destino.setEstado(origen.isEstado());
		destino.setFechaModificacion(LocalDateTime.now());
		destino.setUrl(origen.getUrl());
		destino.setIcono(origen.getIcono());
		destino.setRoles(origen.getRoles());
	}

}
