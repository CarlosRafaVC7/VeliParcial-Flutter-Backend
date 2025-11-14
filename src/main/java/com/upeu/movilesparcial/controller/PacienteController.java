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

import com.upeu.movilesparcial.entity.Paciente;
import com.upeu.movilesparcial.service.PacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public ResponseEntity<List<Paciente>> findAll() {
        List<Paciente> pacientes = pacienteService.findAll();
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/{pacDni}")
    public ResponseEntity<Paciente> findById(@PathVariable String pacDni) {
        Optional<Paciente> paciente = pacienteService.findById(pacDni);
        return paciente.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Paciente> create(@Valid @RequestBody Paciente paciente) {
        Paciente newPaciente = pacienteService.save(paciente);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPaciente);
    }

    @PutMapping("/{pacDni}")
    public ResponseEntity<Paciente> update(@PathVariable String pacDni, @Valid @RequestBody Paciente paciente) {
        Optional<Paciente> existingPaciente = pacienteService.findById(pacDni);
        if (existingPaciente.isPresent()) {
            paciente.setPacDni(pacDni);
            Paciente updatedPaciente = pacienteService.update(paciente);
            return ResponseEntity.ok(updatedPaciente);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{pacDni}")
    public ResponseEntity<Void> delete(@PathVariable String pacDni) {
        Optional<Paciente> existingPaciente = pacienteService.findById(pacDni);
        if (existingPaciente.isPresent()) {
            pacienteService.deleteById(pacDni);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
