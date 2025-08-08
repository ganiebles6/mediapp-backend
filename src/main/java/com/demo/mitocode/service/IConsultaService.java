package com.demo.mitocode.service;

import com.demo.mitocode.dto.ConsultaListaExamenDTO;
import com.demo.mitocode.model.Consulta;

public interface IConsultaService extends IGenericCrudService<Consulta, Integer> {
	
	Consulta completarRegistroConsulta(ConsultaListaExamenDTO dto);

}
