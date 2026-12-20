package com.clinica.es.proyecto_riveralopez_victor.modelo;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "intervencion")
@PrimaryKeyJoinColumn(name = "id_cita")
public class Intervencion extends Cita {

	@Column(name = "duracion_minutos")
	private int duracionMinutos;

	@ManyToMany
	@JoinTable(
		name = "intervencion_cirujano",
		joinColumns = @JoinColumn(name = "id_intervencion"),
		inverseJoinColumns = @JoinColumn(name = "id_cirujano")
	)
	private Set<Cirujano> cirujanos = new HashSet<>();

	public Intervencion() {}

	public int getDuracionMinutos() { return duracionMinutos; }
	public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }
	public Set<Cirujano> getCirujanos() { return cirujanos; }
	public void setCirujanos(Set<Cirujano> cirujanos) { this.cirujanos = cirujanos; }
}