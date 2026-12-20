package com.clinica.es.proyecto_riveralopez_victor.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "revision")
@PrimaryKeyJoinColumn(name = "id_cita")
public class Revision extends Cita {
	public Revision() {}
}