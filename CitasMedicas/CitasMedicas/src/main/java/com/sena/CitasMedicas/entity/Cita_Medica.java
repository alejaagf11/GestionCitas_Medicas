package com.sena.CitasMedicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.print.Doc;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cita_Medica {
    @Id
    @Column(name = "citaMedica_id")
    private String citaId;

    @Column(name = "fecha_cita", nullable = false)
    private String fechaCita;

    @Column(name = "hora_cita", nullable = false)
    private String  horaCita;

    @Column(name = "motivo_cita", nullable = false)
    private String motivoCita;

    @ManyToOne
    @JoinColumn (name = "paciente_id", referencedColumnName = "paciente_id")
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "doctor_id", referencedColumnName = "doctor_id")
    private Doctor doctor;
}
