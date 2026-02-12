package com.instituto.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tblCurso")

public class Curso {

	// Atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idCurso")
	private int id;

	@Column(name = "nombreCurso", nullable = false, length = 100)
	private String nombre;

	@Column(name = "codigoCurso", nullable = false, length = 20, unique = true)
	private String codigo;

	@Column(name = "creditosCurso", nullable = true)
	private int creditos;

	@Column(name = "horasSemanales", nullable = true)
	private int horasSemanales;

	// Constructor
	public Curso() {
	}

	// Getters Y Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public int getCreditos() {
		return creditos; 
	}

	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}

	public int getHorasSemanales() {
		return horasSemanales;
	}

	public void setHorasSemanales(int horasSemanales) {
		this.horasSemanales = horasSemanales;
	}
}
