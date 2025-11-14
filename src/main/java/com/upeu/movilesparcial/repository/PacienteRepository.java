package com.upeu.movilesparcial.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upeu.movilesparcial.entity.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, String> {
}
