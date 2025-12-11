package com.sena.CitasMedicas.service;

import com.sena.CitasMedicas.dto.DoctorCreateDTO;
import com.sena.CitasMedicas.entity.Doctor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DoctorService {
    Doctor registerDoctor (Doctor doctor);

    List<Doctor> listDoctor();

    Doctor updateDoctor (Long doctorId, Doctor doctor);

    void deleteDoctor (Long doctorId) throws Exception;

    Doctor registerDoctorWithDTO(DoctorCreateDTO doctorCreateDTO);
}
