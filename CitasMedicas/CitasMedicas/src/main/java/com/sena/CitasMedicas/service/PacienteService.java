package com.sena.CitasMedicas.service;

import com.sena.CitasMedicas.entity.Paciente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PacienteService {
    Paciente registerPaciente (Paciente paciente);

    List<Paciente> listPaciente();

    Paciente updatePaciente (Long pacienteId, Paciente paciente);

    void deletePaciente (Long pacienteId) throws Exception;
}
