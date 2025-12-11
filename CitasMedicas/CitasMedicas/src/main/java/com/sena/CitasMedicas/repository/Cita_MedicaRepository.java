package com.sena.CitasMedicas.repository;

import com.sena.CitasMedicas.entity.Cita_Medica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Cita_MedicaRepository extends JpaRepository<Cita_Medica, String> {
    List<Cita_Medica> findByPaciente_PacienteId(Long pacienteId);
    List<Cita_Medica> findByDoctor_DoctorId(Long doctorId);
}
