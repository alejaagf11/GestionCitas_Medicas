package com.sena.CitasMedicas.service.implementacion;

import com.sena.CitasMedicas.entity.Especialidad;
import com.sena.CitasMedicas.repository.EspecialidadRepository;
import com.sena.CitasMedicas.service.EspecialidadService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {
    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public Especialidad registerEspecialidad(Especialidad especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Override
    public List<Especialidad> listEspecialidad() {
        return especialidadRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Especialidad updateEspecialidad(String especialidadId, Especialidad especialidad) {
        Especialidad especialidadExistente = especialidadRepository.findById(especialidadId)
                .orElseThrow(()-> new Exception("La especialdiad con el Id " + especialidadId + "no encontrada"));

        especialidadExistente.setEspecialidadDescription(especialidad.getEspecialidadDescription());
        especialidadExistente.setEspecialidadName(especialidad.getEspecialidadName());

        return especialidadRepository.save(especialidadExistente);
    }

    @SneakyThrows
    @Override
    public void deleteEspecialidad(String especialidadId) {
        Especialidad especialidad = especialidadRepository.findById(especialidadId)
                .orElseThrow(()-> new Exception("La especialdiad con el Id " + especialidadId + "no encontrada"));

        especialidadRepository.delete(especialidad);
    }

    @Override
    public List<Especialidad> getListEspecialidad (Integer limit){
        List<Especialidad> all = especialidadRepository.findAll();

        if(limit != null && limit > 0 && limit < all.size()){
            return all.subList(0, limit);
        }

        return all;
    }
}
