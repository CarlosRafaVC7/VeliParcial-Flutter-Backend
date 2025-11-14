package com.upeu.movilesparcial.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upeu.movilesparcial.entity.HistoriaClinica;
import com.upeu.movilesparcial.entity.Medico;
import com.upeu.movilesparcial.entity.Paciente;
import com.upeu.movilesparcial.repository.HistoriaClinicaRepository;
import com.upeu.movilesparcial.repository.MedicoRepository;
import com.upeu.movilesparcial.repository.PacienteRepository;
import com.upeu.movilesparcial.service.HistoriaClinicaService;

@Service
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {

    @Autowired
    private HistoriaClinicaRepository historiaClinicaRepository;
    
    @Autowired
    private PacienteRepository pacienteRepository;
    
    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public List<HistoriaClinica> findAll() {
        return historiaClinicaRepository.findAll();
    }

    @Override
    public Optional<HistoriaClinica> findById(Long histId) {
        return historiaClinicaRepository.findById(histId);
    }

    @Override
    public List<HistoriaClinica> findByPacienteDni(String pacDni) {
        return historiaClinicaRepository.findByPacientePacDni(pacDni);
    }

    @Override
    public List<HistoriaClinica> findByMedicoCmp(Long medCmp) {
        return historiaClinicaRepository.findByMedicoMedCmp(medCmp);
    }

    @Override
    public HistoriaClinica save(HistoriaClinica historiaClinica) {
        // Buscar el paciente existente
        if (historiaClinica.getPaciente() != null && historiaClinica.getPaciente().getPacDni() != null) {
            Paciente paciente = pacienteRepository.findById(historiaClinica.getPaciente().getPacDni())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con DNI: " + historiaClinica.getPaciente().getPacDni()));
            historiaClinica.setPaciente(paciente);
        }
        
        // Buscar el médico existente
        if (historiaClinica.getMedico() != null && historiaClinica.getMedico().getMedCmp() != null) {
            Medico medico = medicoRepository.findById(historiaClinica.getMedico().getMedCmp())
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con CMP: " + historiaClinica.getMedico().getMedCmp()));
            historiaClinica.setMedico(medico);
        }
        
        historiaClinica.setFechaCreacion(LocalDateTime.now());
        historiaClinica.setFechaActualizacion(LocalDateTime.now());
        return historiaClinicaRepository.save(historiaClinica);
    }

    @Override
    public HistoriaClinica update(HistoriaClinica historiaClinica) {
        // Buscar el paciente existente
        if (historiaClinica.getPaciente() != null && historiaClinica.getPaciente().getPacDni() != null) {
            Paciente paciente = pacienteRepository.findById(historiaClinica.getPaciente().getPacDni())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con DNI: " + historiaClinica.getPaciente().getPacDni()));
            historiaClinica.setPaciente(paciente);
        }
        
        // Buscar el médico existente
        if (historiaClinica.getMedico() != null && historiaClinica.getMedico().getMedCmp() != null) {
            Medico medico = medicoRepository.findById(historiaClinica.getMedico().getMedCmp())
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con CMP: " + historiaClinica.getMedico().getMedCmp()));
            historiaClinica.setMedico(medico);
        }
        
        historiaClinica.setFechaActualizacion(LocalDateTime.now());
        return historiaClinicaRepository.save(historiaClinica);
    }

    @Override
    public void deleteById(Long histId) {
        historiaClinicaRepository.deleteById(histId);
    }
}
