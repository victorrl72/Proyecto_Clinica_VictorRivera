package com.clinica.es.proyecto_riveralopez_victor.modelo;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "cirujano")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Cirujano extends Empleado {

	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
		name = "cirujano_especialidad",
		joinColumns = @JoinColumn(name = "id_cirujano"),
		inverseJoinColumns = @JoinColumn(name = "id_especialidad")
	)
	private Set<Especialidad> especialidades = new HashSet<>();

	public Cirujano() {
		setPerfil(Perfil.CIRUGIA);
	}

	public Set<Especialidad> getEspecialidades() { return especialidades; }
	public void setEspecialidades(Set<Especialidad> especialidades) { this.especialidades = especialidades; }
}