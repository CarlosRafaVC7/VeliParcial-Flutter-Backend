package com.upeu.movilesparcial.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upeu.movilesparcial.entity.HistoriaClinica;

@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {
    List<HistoriaClinica> findByPacientePacDni(String pacDni);
    List<HistoriaClinica> findByMedicoMedCmp(Long medCmp);
}
