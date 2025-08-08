package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.Especialidad;
import com.demo.mitocode.repo.IEspecialidadRepo;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.service.IEspecialidadService;

@Service
public class EspecialidadServiceImpl extends CrudServiceImpl<Especialidad, Integer> implements IEspecialidadService {

	@Autowired
	private IEspecialidadRepo repo;
	
	@Override
	protected IGenericRepo<Especialidad, Integer> getRepo() {
		return repo;
	}

}
