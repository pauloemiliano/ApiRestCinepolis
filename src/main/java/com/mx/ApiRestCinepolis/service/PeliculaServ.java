package com.mx.ApiRestCinepolis.service;

import java.util.List;

import com.mx.ApiRestCinepolis.model.Peliculas;

public interface PeliculaServ {
	
	public List<Peliculas> mostrar();
	public String guardar(Peliculas pelicula);
	public Peliculas buscar(Integer idPelicula);
	public boolean editar(Peliculas pelicula);
	public boolean eliminar(Integer idPelicula);
}