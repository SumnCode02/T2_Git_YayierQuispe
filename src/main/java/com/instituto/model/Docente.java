package com.instituto.model;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tblDocente")
public class Docente {

	// Atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	@Column(name = "idDocente")
	private int id;

	@Column(name = "nombreDocente", nullable = false, length = 50)
	private String nombre;
	
	@Column(name = "emailDocente", nullable = true, length = 100)
	private String email;

	@Column(name = "sueldoDocente", nullable = true, precision = 6, scale = 2)
	private BigDecimal sueldo;

	@Column(name = "fechaNacimientoDocente", updatable = false)
	private LocalDate fechaNacimiento;

	// Constructor
	public Docente() {

	}

	// Getters y Setters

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public BigDecimal getSueldo() {
		return sueldo;
	}

	public void setSueldo(BigDecimal sueldo) {
		this.sueldo = sueldo;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

}
