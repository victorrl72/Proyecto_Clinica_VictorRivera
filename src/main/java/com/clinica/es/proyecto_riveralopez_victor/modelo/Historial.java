package com.clinica.es.proyecto_riveralopez_victor.modelo;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "historial")
public class Historial {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "num_historia")
	private Long numHistoria;

	@Column(name = "descripcion", columnDefinition = "TEXT")
	private String descripcion;

	@OneToOne
	@JoinColumn(name = "id_paciente", unique = true, nullable = false)
	private Paciente paciente;

	@ElementCollection
	@CollectionTable(name = "historial_alergia", joinColumns = @JoinColumn(name = "num_historia"))
	@Column(name = "id_alergia")
	private Set<Long> idsAlergias = new HashSet<>();

	public Historial() {}

	public Long getNumHistoria() { return numHistoria; }
	public void setNumHistoria(Long numHistoria) { this.numHistoria = numHistoria; }
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	public Paciente getPaciente() { return paciente; }
	public void setPaciente(Paciente paciente) { this.paciente = paciente; }
	public Set<Long> getIdsAlergias() { return idsAlergias; }
	public void setIdsAlergias(Set<Long> idsAlergias) { this.idsAlergias = idsAlergias; }
}