package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.Examen;
import com.demo.mitocode.repo.IExamenRepo;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.service.IExamenService;

@Service
public class ExamenServiceImpl extends CrudServiceImpl<Examen, Integer> implements IExamenService {

	
	@Autowired
	private IExamenRepo repo;
	
	@Override
	protected IGenericRepo<Examen, Integer> getRepo() {
		return repo;
	}

}
