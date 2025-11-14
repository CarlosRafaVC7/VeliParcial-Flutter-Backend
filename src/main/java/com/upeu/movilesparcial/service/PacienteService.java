package com.upeu.movilesparcial.service;

import java.util.List;
import java.util.Optional;

import com.upeu.movilesparcial.entity.Paciente;

public interface PacienteService {
    List<Paciente> findAll();
    Optional<Paciente> findById(String pacDni);
    Paciente save(Paciente paciente);
    Paciente update(Paciente paciente);
    void deleteById(String pacDni);
}
