package com.mx.ApiRestCinepoliss.ApiRestCinepoliss.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//CREATE TABLE PELICULAS(
//ID_PELI NUMBER PRIMARY KEY,
//NOMBRE VARCHAR2(80) NOT NULL,
//GENERO VARCHAR2(80) NOT NULL,
//PRECIO FLOAT NOT NULL,
//STOCK INT NOT NULL
//); 

@Entity
@Table(name = "PELICULAS")
@Data
public class Peliculas {
	
	@Id
	@Column(name = "ID_PELI", columnDefinition = "NUMBER", nullable = false)
	private Integer diPeli;
	
	@Column(name = "NOMBRE", columnDefinition = "VARCHAR2(80)", nullable = false)
	private String nombre;
	
	@Column(name = "GENERO", columnDefinition = "VARCHAR2(80)", nullable = false)
	private String genero;
	
	@Column(name = "PRECIO", columnDefinition = "FLOAT", nullable = false)
	private String precio;
	
	@Column(name = "STOCK", columnDefinition = "INT", nullable = false)
	private Integer stock;
	

}
