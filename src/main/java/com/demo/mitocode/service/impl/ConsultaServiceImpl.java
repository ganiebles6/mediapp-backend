package com.demo.mitocode.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.mitocode.dto.ConsultaListaExamenDTO;
import com.demo.mitocode.model.Consulta;
import com.demo.mitocode.model.ConsultaExamen;
import com.demo.mitocode.model.ConsultaExamenPK;
import com.demo.mitocode.repo.IConsultaExamenRepo;
import com.demo.mitocode.repo.IConsultaRepo;
import com.demo.mitocode.repo.IGenericRepo;
import com.demo.mitocode.service.IConsultaService;

@Service
public class ConsultaServiceImpl extends CrudServiceImpl<Consulta, Integer> implements IConsultaService {

	@Autowired
	private IConsultaRepo repo;
	
	@Autowired
	private IConsultaExamenRepo repoCe;
	
	@Override
	protected IGenericRepo<Consulta, Integer> getRepo() {
		return repo;
	}

	@Override
	public Consulta completarRegistroConsulta(ConsultaListaExamenDTO consultaExamenDTO) {
		
		consultaExamenDTO.getConsulta().getDetalleConsulta().forEach(det -> det.setConsulta(consultaExamenDTO.getConsulta()));
		repo.save(consultaExamenDTO.getConsulta());
	
	    consultaExamenDTO.getListExamen().forEach(ex -> {
	        ConsultaExamenPK pk = new ConsultaExamenPK();
	        pk.setConsulta(consultaExamenDTO.getConsulta());
	        pk.setExamen(ex);

	        ConsultaExamen ce = new ConsultaExamen();
	        ce.setId(pk);

	        repoCe.save(ce);
	    });
		
		return consultaExamenDTO.getConsulta();
		
	}

}
