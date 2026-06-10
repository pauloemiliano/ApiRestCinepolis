package com.mx.ApiRestCinepolis.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


/* mapear la tabla
 * estereotipos o anotaciones
 */
@Entity
@Table(name="PELICULAS")
@Data

public class Peliculas {

	@Id //identificador unico
	@GeneratedValue
	@Column(name="ID_PELICULA")
	private int idPelicula;

	@Column(name="NOMBRE")
	private String nombre;

	@Column(name="GENERO")
	private String genero;

	@Column(name="PRECIO")
	private Double precio;

	@Column(name="FECHA_ESTRENO")
	private LocalDate fechaEstreno;
}