package com.sena.CitasMedicas.dto;

import com.sena.CitasMedicas.entity.Cita_Medica;
import com.sena.CitasMedicas.entity.Doctor;
import com.sena.CitasMedicas.entity.Paciente;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaMedicaCreateDTO {
    private String citaId;
    private String fechaCita;
    private String horaCita;
    private String motivoCita;

    private Long doctorId;
    private Long pacienteId;

    public Cita_Medica toEntity(Doctor doctor, Paciente paciente){

        Cita_Medica cita = new Cita_Medica();

        cita.setCitaId(this.citaId);
        cita.setFechaCita(this.fechaCita);
        cita.setHoraCita(this.horaCita);
        cita.setMotivoCita(this.motivoCita);

        cita.setDoctor(doctor);
        cita.setPaciente(paciente);

        return cita;
    }
}
