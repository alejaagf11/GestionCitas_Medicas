package com.sena.CitasMedicas.service.implementacion;

import com.sena.CitasMedicas.dto.CitaMedicaCreateDTO;
import com.sena.CitasMedicas.entity.Cita_Medica;
import com.sena.CitasMedicas.entity.Doctor;
import com.sena.CitasMedicas.entity.Paciente;
import com.sena.CitasMedicas.repository.Cita_MedicaRepository;
import com.sena.CitasMedicas.repository.DoctorRepository;
import com.sena.CitasMedicas.repository.PacienteRepository;
import com.sena.CitasMedicas.service.Cita_MedicaService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Cita_MedicaServiceImpl implements Cita_MedicaService {
    @Autowired
    private Cita_MedicaRepository citaMedicaRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public Cita_Medica registerCitaMedica(Cita_Medica citaMedica) {
        return citaMedicaRepository.save(citaMedica);
    }

    @Override
    public List<Cita_Medica> listCitaMedica() {
        return citaMedicaRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Cita_Medica updateCitaMedica(String citaId, Cita_Medica citaMedica) {
       Cita_Medica cita_medicaExistente = citaMedicaRepository.findById(citaId)
               .orElseThrow(()-> new Exception ("Cita medica con Id "+ citaId + "no encontrado"));

       cita_medicaExistente.setFechaCita(citaMedica.getFechaCita());
       cita_medicaExistente.setHoraCita(citaMedica.getHoraCita());
       cita_medicaExistente.setMotivoCita(citaMedica.getMotivoCita());
       cita_medicaExistente.setDoctor(citaMedica.getDoctor());
       cita_medicaExistente.setPaciente(citaMedica.getPaciente());

       return citaMedicaRepository.save(cita_medicaExistente);
    }

    @SneakyThrows
    @Override
    public void deleteCitaMedica(String citaId) {
      Cita_Medica cita_medica = citaMedicaRepository.findById(citaId)
              .orElseThrow(()-> new Exception("Cita medica con el Id " + citaId + "no encontrada"));

      citaMedicaRepository.delete(cita_medica);
    }

    @Override
    public List<Cita_Medica> getCitaPorPaciente(Long paciente) {
        return citaMedicaRepository.findByPaciente_PacienteId(paciente);
    }

    @Override
    public List<Cita_Medica> getCitaPorDoctor(Long doctor) {
        return citaMedicaRepository.findByDoctor_DoctorId(doctor);
    }

    @Override
    @SneakyThrows
    public Cita_Medica registerCitaWithDTO(CitaMedicaCreateDTO citaMedicaCreateDTO){

        Doctor doctor = doctorRepository.findById(citaMedicaCreateDTO.getDoctorId())
                .orElseThrow(() -> new Exception("Doctor con Id" + citaMedicaCreateDTO.getDoctorId() + "no encontrado"));

        Paciente paciente = pacienteRepository.findById(citaMedicaCreateDTO.getPacienteId())
                .orElseThrow(() -> new Exception ("Paciente con el Id"+ citaMedicaCreateDTO.getPacienteId() +"no encontrado"));

        return citaMedicaRepository.save(citaMedicaCreateDTO.toEntity(doctor, paciente));

    }



}
