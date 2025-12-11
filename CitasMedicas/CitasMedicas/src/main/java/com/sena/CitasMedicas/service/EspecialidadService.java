package com.sena.CitasMedicas.service;

import com.sena.CitasMedicas.entity.Especialidad;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EspecialidadService {

    Especialidad registerEspecialidad (Especialidad especialidad);

    List<Especialidad> listEspecialidad();

    Especialidad updateEspecialidad (String especialidadId, Especialidad especialidad);

    void deleteEspecialidad (String especialidadId) throws Exception;

    List<Especialidad> getListEspecialidad (Integer limit);
}
