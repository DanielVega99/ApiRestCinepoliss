package com.mx.ApiRestCinepoliss.ApiRestCinepoliss.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestCinepoliss.ApiRestCinepoliss.model.Peliculas;

public interface PeliculasDao extends JpaRepository<Peliculas, Integer> {

}
