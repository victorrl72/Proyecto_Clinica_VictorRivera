package com.clinica.es.proyecto_riveralopez_victor.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinica.es.proyecto_riveralopez_victor.modelo.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
	Empleado findByUsuario(String usuario);
	boolean existsByUsuario(String usuario);
	boolean existsByNifNie(String nifNie);
}