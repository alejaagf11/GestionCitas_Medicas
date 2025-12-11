package com.sena.CitasMedicas.service.implementacion;

import com.sena.CitasMedicas.entity.Paciente;
import com.sena.CitasMedicas.repository.PacienteRepository;
import com.sena.CitasMedicas.service.PacienteService;
import lombok.SneakyThrows;
import org.aspectj.apache.bcel.ExceptionConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {
    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public Paciente registerPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public List<Paciente> listPaciente() {
        return pacienteRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Paciente updatePaciente(Long pacienteId, Paciente paciente) {
       Paciente pacienteExistente = pacienteRepository.findById(pacienteId)
               .orElseThrow(()-> new Exception("Paciente con el Id "+ pacienteId + "no encontrado"));

       pacienteExistente.setPacienteAddress(paciente.getPacienteAddress());
       pacienteExistente.setPacienteEmail(paciente.getPacienteEmail());
       pacienteExistente.setPacienteDocument(paciente.getPacienteDocument());
       pacienteExistente.setPacientePhone(paciente.getPacientePhone());
       pacienteExistente.setPacienteName(paciente.getPacienteName());

       return pacienteRepository.save(pacienteExistente);
    }

    @SneakyThrows
    @Override
    public void deletePaciente(Long pacienteId){
      Paciente paciente= pacienteRepository.findById(pacienteId)
              .orElseThrow(() -> new Exception("Paciente con el Id "+ pacienteId + "no encontrado"));
      pacienteRepository.delete(paciente);
    }
}
