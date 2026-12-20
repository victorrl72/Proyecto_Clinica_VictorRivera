package com.clinica.es.proyecto_riveralopez_victor.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleado")
@Inheritance(strategy = InheritanceType.JOINED)
public class Empleado {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_empleado")
	private Long id;

	@Column(name = "nombre_apellidos", nullable = false)
	private String nombreApellidos;

	@Column(name = "telefono")
	private String telefono;

	@Column(name = "email")
	private String email;

	@Column(name = "nif_nie", unique = true, nullable = false)
	private String nifNie;

	@Column(name = "direccion")
	private String direccion;

	@Column(name = "usuario", unique = true, nullable = false)
	private String usuario;

	@Column(name = "password", nullable = false)
	private String password;

	@Enumerated(EnumType.STRING)
	@Column(name = "perfil", nullable = false)
	private Perfil perfil;

	public Empleado() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombreApellidos() { return nombreApellidos; }
	public void setNombreApellidos(String nombreApellidos) { this.nombreApellidos = nombreApellidos; }
	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getNifNie() { return nifNie; }
	public void setNifNie(String nifNie) { this.nifNie = nifNie; }
	public String getDireccion() { return direccion; }
	public void setDireccion(String direccion) { this.direccion = direccion; }
	public String getUsuario() { return usuario; }
	public void setUsuario(String usuario) { this.usuario = usuario; }
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	public Perfil getPerfil() { return perfil; }
	public void setPerfil(Perfil perfil) { this.perfil = perfil; }
}