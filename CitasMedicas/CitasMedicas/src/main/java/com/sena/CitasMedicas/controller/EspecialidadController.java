package com.sena.CitasMedicas.controller;

import com.sena.CitasMedicas.entity.Especialidad;
import com.sena.CitasMedicas.service.EspecialidadService;
import lombok.Lombok;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/especialidad")
public class EspecialidadController {

    @Autowired
    private EspecialidadService especialidadService;

    @PostMapping("/register")
    private ResponseEntity<?> registerEspecialidad (@RequestBody Especialidad especialidad){
        Especialidad newEspecialida = especialidadService.registerEspecialidad(especialidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(newEspecialida);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Especialidad>> listEspecialidad (){
        List<Especialidad> especialidades = especialidadService.listEspecialidad();
        return ResponseEntity.ok(especialidades);
    }

    @PutMapping("/update/{especialidadId}")
    public ResponseEntity<?> updateEspecialidad(@PathVariable String especialidadId, @RequestBody Especialidad especialidad){
        try{
            Especialidad especialidadDB = especialidadService.updateEspecialidad(especialidadId, especialidad);
            return ResponseEntity.ok(especialidadDB);
        }catch (Exception exception){
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{especialidadId}")
    public ResponseEntity<?> deleteEspecialidad(@PathVariable String especialidadId){
        try{
            especialidadService.deleteEspecialidad(especialidadId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception);
        }
    }

    @GetMapping("/listQuery")
    public ResponseEntity<List<Especialidad>> getListEspecialidad(@RequestParam(name = "limit",required = false) Integer limit){
        List<Especialidad> especialidades = especialidadService.getListEspecialidad(limit);
        return ResponseEntity.ok(especialidades);
    }
}
