package com.demo.mitocode.service;

import java.util.List;

public interface IGenericCrudService<T, ID> {

	T registrar(T t) throws Exception;
	T modificar(T t) throws Exception;;
	List<T> listar() throws Exception;;
	T listarPorId(ID id) throws Exception;;
	void eliminar(T t) throws Exception;;
}
