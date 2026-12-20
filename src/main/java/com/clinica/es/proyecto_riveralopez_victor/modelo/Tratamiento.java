package com.clinica.es.proyecto_riveralopez_victor.modelo;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tratamiento")
public class Tratamiento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_tratamiento")
	private Long id;

	@Column(name = "nombre", nullable = false)
	private String nombre;

	@Column(name = "fecha_inicio")
	private LocalDate fechaInicio;

	@Column(name = "consentimiento")
	private boolean consentimiento;

	@Column(name = "informe_global", columnDefinition = "TEXT")
	private String informeGlobal;

	@ManyToOne
	@JoinColumn(name = "id_paciente", nullable = false)
	private Paciente paciente;

	@OneToMany(mappedBy = "tratamiento", cascade = CascadeType.ALL)
	private Set<Cita> citas = new HashSet<>();

	public Tratamiento() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public LocalDate getFechaInicio() { return fechaInicio; }
	public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
	public boolean isConsentimiento() { return consentimiento; }
	public void setConsentimiento(boolean consentimiento) { this.consentimiento = consentimiento; }
	public String getInformeGlobal() { return informeGlobal; }
	public void setInformeGlobal(String informeGlobal) { this.informeGlobal = informeGlobal; }
	public Paciente getPaciente() { return paciente; }
	public void setPaciente(Paciente paciente) { this.paciente = paciente; }
	public Set<Cita> getCitas() { return citas; }
	public void setCitas(Set<Cita> citas) { this.citas = citas; }
}