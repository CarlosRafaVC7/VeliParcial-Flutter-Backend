package com.upeu.movilesparcial.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoriaClinica {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long histId;

    @ManyToOne
    @JoinColumn(name = "pac_dni", nullable = false)
    @NotNull(message = "El paciente es obligatorio")
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "med_cmp", nullable = false)
    @NotNull(message = "El médico es obligatorio")
    private Medico medico;

    @NotNull(message = "La fecha de atención es obligatoria")
    @PastOrPresent(message = "La fecha de atención no puede ser futura")
    private LocalDate histFechaAtencion;
    
    @NotBlank(message = "El diagnóstico es obligatorio")
    @Size(min = 5, max = 500, message = "El diagnóstico debe tener entre 5 y 500 caracteres")
    private String histDiagnostico;
    
    @Size(max = 1000, message = "El análisis debe tener máximo 1000 caracteres")
    private String histAnalisis;
    
    @Size(max = 1000, message = "El tratamiento debe tener máximo 1000 caracteres")
    private String histTratamiento;
    
    @Builder.Default
    private Boolean estado = true;

    @Builder.Default
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
    @Builder.Default
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
}
