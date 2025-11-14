package com.upeu.movilesparcial.service;

import java.util.List;
import java.util.Optional;

import com.upeu.movilesparcial.entity.Medico;

public interface MedicoService {
    List<Medico> findAll();
    Optional<Medico> findById(Long medCmp);
    Medico save(Medico medico);
    Medico update(Medico medico);
    void deleteById(Long medCmp);
}
