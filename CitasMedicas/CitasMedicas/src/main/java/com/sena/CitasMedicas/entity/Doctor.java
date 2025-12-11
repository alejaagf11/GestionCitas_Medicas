package com.sena.CitasMedicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "doctor_name", nullable = false)
    private String doctorName;

    @Column(name = "doctor_professionalCard", nullable = false)
    private String professionalCard;

    @Column(name = "doctor_phone", nullable = false)
    private String doctorPhone;

    @Column(name = "doctor_email", nullable = false)
    private String doctorEmail;

    @ManyToOne
    @JoinColumn (name = "espacialidad_id",referencedColumnName = "especialidad_id")
    private Especialidad especialidad;


}
