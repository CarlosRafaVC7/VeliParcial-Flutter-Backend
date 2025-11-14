package com.upeu.movilesparcial.serviceImpl;

import java.time.LocalDateTime;
	
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upeu.movilesparcial.entity.Paciente;
import com.upeu.movilesparcial.repository.PacienteRepository;
import com.upeu.movilesparcial.service.PacienteService;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public List<Paciente> findAll() {
        return pacienteRepository.findAll();
    }

    @Override
    public Optional<Paciente> findById(String pacDni) {
        return pacienteRepository.findById(pacDni);
    }

    @Override
    public Paciente save(Paciente paciente) {
        paciente.setFechaCreacion(LocalDateTime.now());
        paciente.setFechaActualizacion(LocalDateTime.now());
        return pacienteRepository.save(paciente);
    }

    @Override
    public Paciente update(Paciente paciente) {
        paciente.setFechaActualizacion(LocalDateTime.now());
        return pacienteRepository.save(paciente);
    }

    @Override
    public void deleteById(String pacDni) {
        pacienteRepository.deleteById(pacDni);
    }
}
