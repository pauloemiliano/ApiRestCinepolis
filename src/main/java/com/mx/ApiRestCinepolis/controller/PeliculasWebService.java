package com.mx.ApiRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.service.PeliculaServImp;

import org.springframework.web.bind.annotation.GetMapping;

// web service ees una tecnologia que me permite comunicar 2 componetes en diferentes lenguajes  cliente y servidor
//dos tipos de web service   1 webservice de tipo rest --- json -- formato de texto plano

@RestController
@RequestMapping(path = "api/v1")
@CrossOrigin

public class PeliculasWebService {

	//INYECCION DE INDEPNDENCIA
	@Autowired
	PeliculaServImp peliculaServImp;

	//PROBAR NUESTRAS PETICIONES NECESITAMOS FORMAR LA URL
	// http://localhost:9001/api/v1/mostrar
	@GetMapping(path = "mostrar")
	public List<Peliculas> mostrarRegistros() {

		return peliculaServImp.mostrar();

	}
}