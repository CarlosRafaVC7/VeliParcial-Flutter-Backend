package com.upeu.movilesparcial.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upeu.movilesparcial.entity.Medico;
import com.upeu.movilesparcial.repository.MedicoRepository;
import com.upeu.movilesparcial.service.MedicoService;

@Service
public class MedicoServiceImpl implements MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public List<Medico> findAll() {
        return medicoRepository.findAll();
    }

    @Override
    public Optional<Medico> findById(Long medCmp) {
        return medicoRepository.findById(medCmp);
    }

    @Override
    public Medico save(Medico medico) {
        medico.setFechaCreacion(LocalDateTime.now());
        medico.setFechaActualizacion(LocalDateTime.now());
        return medicoRepository.save(medico);
    }

    @Override
    public Medico update(Medico medico) {
        medico.setFechaActualizacion(LocalDateTime.now());
        return medicoRepository.save(medico);
    }

    @Override
    public void deleteById(Long medCmp) {
        medicoRepository.deleteById(medCmp);
    }
}
