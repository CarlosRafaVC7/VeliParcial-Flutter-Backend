package com.upeu.movilesparcial.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upeu.movilesparcial.entity.HistoriaClinica;
import com.upeu.movilesparcial.service.HistoriaClinicaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/historias-clinicas")
public class HistoriaClinicaController {

    @Autowired
    private HistoriaClinicaService historiaClinicaService;

    @GetMapping
    public ResponseEntity<List<HistoriaClinica>> findAll() {
        List<HistoriaClinica> historias = historiaClinicaService.findAll();
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/{histId}")
    public ResponseEntity<HistoriaClinica> findById(@PathVariable Long histId) {
        Optional<HistoriaClinica> historia = historiaClinicaService.findById(histId);
        return historia.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/paciente/{pacDni}")
    public ResponseEntity<List<HistoriaClinica>> findByPacienteDni(@PathVariable String pacDni) {
        List<HistoriaClinica> historias = historiaClinicaService.findByPacienteDni(pacDni);
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/medico/{medCmp}")
    public ResponseEntity<List<HistoriaClinica>> findByMedicoCmp(@PathVariable Long medCmp) {
        List<HistoriaClinica> historias = historiaClinicaService.findByMedicoCmp(medCmp);
        return ResponseEntity.ok(historias);
    }

    @PostMapping
    public ResponseEntity<HistoriaClinica> create(@Valid @RequestBody HistoriaClinica historiaClinica) {
        HistoriaClinica newHistoria = historiaClinicaService.save(historiaClinica);
        return ResponseEntity.status(HttpStatus.CREATED).body(newHistoria);
    }

    @PutMapping("/{histId}")
    public ResponseEntity<HistoriaClinica> update(@PathVariable Long histId, @Valid @RequestBody HistoriaClinica historiaClinica) {
        Optional<HistoriaClinica> existingHistoria = historiaClinicaService.findById(histId);
        if (existingHistoria.isPresent()) {
            historiaClinica.setHistId(histId);
            HistoriaClinica updatedHistoria = historiaClinicaService.update(historiaClinica);
            return ResponseEntity.ok(updatedHistoria);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{histId}")
    public ResponseEntity<Void> delete(@PathVariable Long histId) {
        Optional<HistoriaClinica> existingHistoria = historiaClinicaService.findById(histId);
        if (existingHistoria.isPresent()) {
            historiaClinicaService.deleteById(histId);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
