package com.upeu.movilesparcial.service;

import java.util.List;
import java.util.Optional;

import com.upeu.movilesparcial.entity.HistoriaClinica;

public interface HistoriaClinicaService {
    List<HistoriaClinica> findAll();
    Optional<HistoriaClinica> findById(Long histId);
    List<HistoriaClinica> findByPacienteDni(String pacDni);
    List<HistoriaClinica> findByMedicoCmp(Long medCmp);
    HistoriaClinica save(HistoriaClinica historiaClinica);
    HistoriaClinica update(HistoriaClinica historiaClinica);
    void deleteById(Long histId);
}
