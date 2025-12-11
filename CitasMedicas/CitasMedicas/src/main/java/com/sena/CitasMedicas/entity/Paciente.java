package com.sena.CitasMedicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "paciente_id")
    private Long pacienteId;

    @Column(name = "paciente_name", nullable = false)
    private String pacienteName;

    @Column(name = "paciente_document", nullable = false)
    private String pacienteDocument;

    @Column(name = "paciente_phone", nullable = false)
    private String pacientePhone;

    @Column(name = "paciente_email", nullable = false)
    private String pacienteEmail;

    @Column(name = "paciente_address", nullable = false)
    private String pacienteAddress;
}
