package com.clinica.es.proyecto_riveralopez_victor.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.clinica.es.proyecto_riveralopez_victor.modelo.Empleado;
import com.clinica.es.proyecto_riveralopez_victor.modelo.Perfil;
import com.clinica.es.proyecto_riveralopez_victor.repositorios.EmpleadoRepository;

@Service
public class EmpleadoService {

	@Autowired
	private EmpleadoRepository empleadoRepository;

	@Value("${admin.user}")
	private String adminUser;

	@Value("${admin.password}")
	private String adminPassword;

	/**
	 * Valida las credenciales y devuelve el perfil correspondienteo null si el usuario o contraseña no son correctos
	 */
	public Perfil autenticar(String usuario, String password) {
		if (usuario == null || password == null || usuario.isBlank() || password.isBlank()) {
			return null;
		}

		// 1. Comprobar si es el Administrador de application.properties
		if (usuario.equals(adminUser) && password.equals(adminPassword)) {
			return Perfil.ADMIN;
		}

		// 2. Buscar empleado en MySQL
		Empleado emp = empleadoRepository.findByUsuario(usuario);
		if (emp != null && password.equals(emp.getPassword())) {
			return emp.getPerfil();
		}

		return null;
	}
}