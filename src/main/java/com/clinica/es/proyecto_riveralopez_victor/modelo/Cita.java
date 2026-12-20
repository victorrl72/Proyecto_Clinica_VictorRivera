package com.clinica.es.proyecto_riveralopez_victor.modelo;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cita")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Cita {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cita")
	private Long id;

	@Column(name = "fecha_hora", nullable = false)
	private LocalDateTime fechaHora;

	@Column(name = "anotacion", columnDefinition = "TEXT")
	private String anotacion;

	@ManyToOne
	@JoinColumn(name = "id_tratamiento", nullable = false)
	private Tratamiento tratamiento;

	@ManyToOne
	@JoinColumn(name = "id_enfermero")
	private Enfermeria enfermero;

	public Cita() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public LocalDateTime getFechaHora() { return fechaHora; }
	public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
	public String getAnotacion() { return anotacion; }
	public void setAnotacion(String anotacion) { this.anotacion = anotacion; }
	public Tratamiento getTratamiento() { return tratamiento; }
	public void setTratamiento(Tratamiento tratamiento) { this.tratamiento = tratamiento; }
	public Enfermeria getEnfermero() { return enfermero; }
	public void setEnfermero(Enfermeria enfermero) { this.enfermero = enfermero; }
}