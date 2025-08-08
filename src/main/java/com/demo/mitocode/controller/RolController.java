package com.demo.mitocode.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.mitocode.model.Rol;
import com.demo.mitocode.service.IRolService;

@RestController
@RequestMapping("/api/rol")
public class RolController {
	
	@Autowired
	private IRolService service;
	
	@PostMapping("save")
	public ResponseEntity<Rol> save(@RequestBody Rol rol) throws Exception {
		Rol nuevo = service.registrar(rol);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}

}
