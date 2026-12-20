package com.clinica.es.proyecto_riveralopez_victor.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "secretariado")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Secretariado extends Empleado {

	@Column(name = "anios_experiencia")
	private int aniosExperiencia;

	public Secretariado() {
		setPerfil(Perfil.SECRETARIADO);
	}

	public int getAniosExperiencia() { return aniosExperiencia; }
	public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }
}