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

import com.upeu.movilesparcial.entity.Medico;
import com.upeu.movilesparcial.service.MedicoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> findAll() {
        List<Medico> medicos = medicoService.findAll();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/{medCmp}")
    public ResponseEntity<Medico> findById(@PathVariable Long medCmp) {
        Optional<Medico> medico = medicoService.findById(medCmp);
        return medico.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Medico> create(@Valid @RequestBody Medico medico) {
        Medico newMedico = medicoService.save(medico);
        return ResponseEntity.status(HttpStatus.CREATED).body(newMedico);
    }

    @PutMapping("/{medCmp}")
    public ResponseEntity<Medico> update(@PathVariable Long medCmp, @Valid @RequestBody Medico medico) {
        Optional<Medico> existingMedico = medicoService.findById(medCmp);
        if (existingMedico.isPresent()) {
            medico.setMedCmp(medCmp);
            Medico updatedMedico = medicoService.update(medico);
            return ResponseEntity.ok(updatedMedico);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{medCmp}")
    public ResponseEntity<Void> delete(@PathVariable Long medCmp) {
        Optional<Medico> existingMedico = medicoService.findById(medCmp);
        if (existingMedico.isPresent()) {
            medicoService.deleteById(medCmp);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
