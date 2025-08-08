package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.model.TipoDocumento;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.repo.ITipoDocumentoRepo;
import com.demo.mitocode.service.ITipoDocumentoService;

@Service
public class TipoDocumentoServiceImpl extends CrudServiceImpl<TipoDocumento, Integer> implements ITipoDocumentoService {
	
	
	@Autowired
	private ITipoDocumentoRepo tipoDocumentoRepo;

	@Override
	protected IGenericRepo<TipoDocumento, Integer> getRepo() {
		return tipoDocumentoRepo;
	}


}
