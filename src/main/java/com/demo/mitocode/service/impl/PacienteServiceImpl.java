package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.Paciente;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.repo.IPacienteRepo;
import com.demo.mitocode.service.IPacienteService;

@Service
public class PacienteServiceImpl extends CrudServiceImpl<Paciente, Integer> implements IPacienteService {

	@Autowired
	private IPacienteRepo pacienteRepo;

	@Override
	protected IGenericRepo<Paciente, Integer> getRepo() {
		return pacienteRepo;
	}

}
