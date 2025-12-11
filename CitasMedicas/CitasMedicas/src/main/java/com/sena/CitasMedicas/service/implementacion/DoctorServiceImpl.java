package com.sena.CitasMedicas.service.implementacion;

import com.sena.CitasMedicas.dto.DoctorCreateDTO;
import com.sena.CitasMedicas.entity.Doctor;
import com.sena.CitasMedicas.entity.Especialidad;
import com.sena.CitasMedicas.entity.Paciente;
import com.sena.CitasMedicas.repository.DoctorRepository;
import com.sena.CitasMedicas.repository.EspecialidadRepository;
import com.sena.CitasMedicas.service.DoctorService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public Doctor registerDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> listDoctor() {
        return doctorRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Doctor updateDoctor(Long doctorId, Doctor doctor) {
        Doctor doctorExistente = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new Exception("Doctor con el Id "+ doctorId + "no encontrado"));

        doctorExistente.setDoctorEmail(doctor.getDoctorEmail());
        doctorExistente.setDoctorName(doctor.getDoctorName());
        doctorExistente.setDoctorPhone(doctor.getDoctorPhone());
        doctorExistente.setEspecialidad(doctor.getEspecialidad());
        doctorExistente.setProfessionalCard(doctor.getProfessionalCard());

        return doctorRepository.save(doctorExistente);
    }

    @SneakyThrows
    @Override
    public void deleteDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new Exception("Doctor con el Id "+ doctorId + "no encontrado"));
        doctorRepository.delete(doctor);
    }

    @Override
    @SneakyThrows
    public Doctor registerDoctorWithDTO(DoctorCreateDTO doctorCreateDTO){
        Especialidad especialidad = especialidadRepository.findById(doctorCreateDTO.getEspecialidadId())
                .orElseThrow(()-> new Exception("Especialidad con el Id"+ doctorCreateDTO.getEspecialidadId() + "no encontrado"));
        return doctorRepository.save(doctorCreateDTO.toEntity(especialidad));
    }
}
