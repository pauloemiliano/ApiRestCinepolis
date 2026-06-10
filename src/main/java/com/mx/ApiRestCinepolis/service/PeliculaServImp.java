package com.mx.ApiRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.dao.PeliculasDAO;
import com.mx.ApiRestCinepolis.model.Peliculas;

// para indicar que realizaremos un servicio rrestfull
@Service

public class PeliculaServImp implements PeliculaServ{

	//realizar la inyeccion de dependencia
	//autowires me permite tener un mejor control de los objetos que se inicilizan
	@Autowired
	PeliculasDAO peliculasDAO;

	@Transactional(readOnly = true)// metodo solo lectura no afecta tabla

	@Override
	public List<Peliculas> mostrar() {

		List<Peliculas> registrosTabla = peliculasDAO.findAll();
		return registrosTabla;
	}

	@Override
	public String guardar(Peliculas pelicula) {
		return null;
	}

	@Override
	public Peliculas buscar(Integer idPelicula) {
		return null;
	}

	@Override
	public boolean editar(Peliculas pelicula) {
		return false;
	}

	@Override
	public boolean eliminar(Integer idPelicula) {
		return false;
	}
}