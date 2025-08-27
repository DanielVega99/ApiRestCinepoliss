package com.mx.ApiRestCinepoliss.ApiRestCinepoliss.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepoliss.ApiRestCinepoliss.dao.PeliculasDao;
import com.mx.ApiRestCinepoliss.ApiRestCinepoliss.model.Peliculas;

@Service
public class PeliculasServImp {
	
	@Autowired
	PeliculasDao peliculasDao;
	
	@Transactional(readOnly = true)
	public List<Peliculas> mostrar(){
		List<Peliculas> nuevaLista = peliculasDao.findAll();
		return nuevaLista;
	}

}
