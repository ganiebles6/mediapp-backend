package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.Medico;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.repo.IMedicoRepo;
import com.demo.mitocode.service.IMedicoService;

@Service
public class MedicoServiceImpl extends CrudServiceImpl<Medico, Integer> implements IMedicoService {
	
	@Autowired
	private IMedicoRepo medicoRepo;

	@Override
	protected IGenericRepo<Medico, Integer> getRepo() {
		return medicoRepo;
	}

}
