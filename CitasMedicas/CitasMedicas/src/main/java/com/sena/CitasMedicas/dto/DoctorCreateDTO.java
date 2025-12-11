package com.sena.CitasMedicas.dto;

import com.sena.CitasMedicas.entity.Doctor;
import com.sena.CitasMedicas.entity.Especialidad;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorCreateDTO {

    private Long doctorId;
    private String doctorName;
    private String professionalCard;
    private String doctorPhone;
    private String doctorEmail;
    private String especialidadId;

    public Doctor toEntity (Especialidad especialidad){
        Doctor doctor = new Doctor();

        doctor.setDoctorName(this.doctorName);
        doctor.setProfessionalCard(this.professionalCard);
        doctor.setDoctorPhone(this.doctorPhone);
        doctor.setDoctorEmail(this.doctorEmail);
        doctor.setEspecialidad(especialidad);

        return doctor;
    }

}
