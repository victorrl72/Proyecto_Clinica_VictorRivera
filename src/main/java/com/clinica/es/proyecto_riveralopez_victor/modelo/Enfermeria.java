package com.clinica.es.proyecto_riveralopez_victor.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "enfermeria")
@PrimaryKeyJoinColumn(name = "id_empleado")
public class Enfermeria extends Empleado {

	@Column(name = "categoria", length = 1)
	private char categoria;

	public Enfermeria() {
		setPerfil(Perfil.ENFERMERIA);
	}

	public char getCategoria() { return categoria; }
	public void setCategoria(char categoria) { this.categoria = categoria; }
}