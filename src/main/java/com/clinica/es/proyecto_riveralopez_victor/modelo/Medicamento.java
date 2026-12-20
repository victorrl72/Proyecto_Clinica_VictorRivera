package com.clinica.es.proyecto_riveralopez_victor.modelo;

import java.io.Serializable;

public class Medicamento implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long idMedicamento;
	private String nombre;
	private String principioActivo;
	private double dosisMaxDiariaMg;

	public Medicamento() {}

	public Medicamento(Long idMedicamento, String nombre, String principioActivo, double dosisMaxDiariaMg) {
		this.idMedicamento = idMedicamento;
		this.nombre = nombre;
		this.principioActivo = principioActivo;
		this.dosisMaxDiariaMg = dosisMaxDiariaMg;
	}

	public Long getIdMedicamento() { return idMedicamento; }
	public void setIdMedicamento(Long idMedicamento) { this.idMedicamento = idMedicamento; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getPrincipioActivo() { return principioActivo; }
	public void setPrincipioActivo(String principioActivo) { this.principioActivo = principioActivo; }
	public double getDosisMaxDiariaMg() { return dosisMaxDiariaMg; }
	public void setDosisMaxDiariaMg(double dosisMaxDiariaMg) { this.dosisMaxDiariaMg = dosisMaxDiariaMg; }
}
