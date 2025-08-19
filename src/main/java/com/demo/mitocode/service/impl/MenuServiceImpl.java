package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.Menu;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.repo.IMenuRepo;
import com.demo.mitocode.service.IMenuService;

@Service
public class MenuServiceImpl extends CrudServiceImpl<Menu, Integer> implements IMenuService{

	@Autowired
	private IMenuRepo repo;
	
	
	@Override
	protected IGenericRepo<Menu, Integer> getRepo() {
		// TODO Auto-generated method stub
		return repo;
	}
	

}
