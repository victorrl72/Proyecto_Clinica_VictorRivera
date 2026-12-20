package com.clinica.es.proyecto_riveralopez_victor.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinica.es.proyecto_riveralopez_victor.modelo.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
	boolean existsByNifNie(String nifNie);
}