package com.mx.ApiRestCinepoliss.ApiRestCinepoliss.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepoliss.ApiRestCinepoliss.model.Peliculas;
import com.mx.ApiRestCinepoliss.ApiRestCinepoliss.service.PeliculasServImp;

@RestController
@RequestMapping(path = "WebServicePeliculas")
@CrossOrigin
public class WebServicePeliculas {
	
	@Autowired
	PeliculasServImp peliculaServImp;
	
	//http://localhost:9000/WebServicePeliculas/mostrarPeliculas
	@GetMapping(path = "mostrarPeliculas")
	public List<Peliculas> mostrar(){
		return peliculaServImp.mostrar();
	}

}
