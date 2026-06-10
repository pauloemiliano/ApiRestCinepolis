package com.mx.ApiRestCinepolis.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestCinepolis.model.Peliculas;

// Sping data tiene dos repositorios 
//1 jparepositori --1 tiene los metodos del crud y la paginacion 
//2 crudrepository -- tiene los metodos del crud 

public interface PeliculasDAO extends JpaRepository<Peliculas, Integer>{

}