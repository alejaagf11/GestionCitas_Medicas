package com.sena.CitasMedicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Especialidad {
    @Id
    @Column(name = "especialidad_id")
    private String especialidadId;

    @Column(name = "especialidad_name", nullable = false)
    private String especialidadName;

    @Column(name = "especialidad_description", nullable = false)
    private String especialidadDescription;
}
