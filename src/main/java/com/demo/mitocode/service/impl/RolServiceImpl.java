package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.Rol;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.repo.IRolRepo;
import com.demo.mitocode.service.IRolService;

@Service
public class RolServiceImpl extends CrudServiceImpl<Rol, Integer> implements IRolService{

	@Autowired
	private IRolRepo repo;
	
	@Override
	protected IGenericRepo<Rol, Integer> getRepo() {
		return repo;
	}

}
