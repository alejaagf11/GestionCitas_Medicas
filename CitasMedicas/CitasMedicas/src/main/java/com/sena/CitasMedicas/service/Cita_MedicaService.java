package com.sena.CitasMedicas.service;

import com.sena.CitasMedicas.dto.CitaMedicaCreateDTO;
import com.sena.CitasMedicas.entity.Cita_Medica;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface Cita_MedicaService {
    Cita_Medica registerCitaMedica (Cita_Medica citaMedica);

    List<Cita_Medica> listCitaMedica ();

    Cita_Medica updateCitaMedica (String citaId, Cita_Medica citaMedica);

    void deleteCitaMedica (String citaId) throws Exception;

    List<Cita_Medica> getCitaPorPaciente (Long paciente);

    List<Cita_Medica> getCitaPorDoctor(Long doctor);

    Cita_Medica registerCitaWithDTO(CitaMedicaCreateDTO citaMedicaCreateDTO);

}
