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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "paciente")
public class Paciente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_paciente")
	private Long id;

	@Column(name = "nombre_completo", nullable = false)
	private String nombreCompleto;

	@Column(name = "fecha_nacimiento")
	private LocalDate fechaNacimiento;

	@Column(name = "telefono")
	private String telefono;

	@Column(name = "email")
	private String email;

	@Column(name = "direccion")
	private String direccion;

	@Column(name = "nif_nie", unique = true, nullable = false)
	private String nifNie;

	@OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
	private Historial historial;

	@OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL)
	private Set<Tratamiento> tratamientos = new HashSet<>();

	public Paciente() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombreCompleto() { return nombreCompleto; }
	public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
	public LocalDate getFechaNacimiento() { return fechaNacimiento; }
	public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getDireccion() { return direccion; }
	public void setDireccion(String direccion) { this.direccion = direccion; }
	public String getNifNie() { return nifNie; }
	public void setNifNie(String nifNie) { this.nifNie = nifNie; }
	public Historial getHistorial() { return historial; }
	public void setHistorial(Historial historial) { this.historial = historial; }
	public Set<Tratamiento> getTratamientos() { return tratamientos; }
	public void setTratamientos(Set<Tratamiento> tratamientos) { this.tratamientos = tratamientos; }
}