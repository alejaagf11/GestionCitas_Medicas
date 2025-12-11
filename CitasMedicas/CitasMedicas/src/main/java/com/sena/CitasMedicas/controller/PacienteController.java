package com.sena.CitasMedicas.controller;

import com.sena.CitasMedicas.entity.Paciente;
import com.sena.CitasMedicas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paciente")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @PostMapping("/register")
    private ResponseEntity<?> registerPaciente (@RequestBody Paciente paciente){
        Paciente newPaciente = pacienteService.registerPaciente(paciente);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPaciente);
    }

    @GetMapping("/list")
    private ResponseEntity<List<Paciente>> listPaciente(){
        List<Paciente> pacientes = pacienteService.listPaciente();
        return ResponseEntity.ok(pacientes);
    }

    @PutMapping("/update/{pacienteId}")
    private ResponseEntity<?> updatePaciente (@PathVariable Long pacienteId, @RequestBody Paciente paciente){
        try {
            Paciente pacienteDB = pacienteService.updatePaciente(pacienteId, paciente);
            return ResponseEntity.ok(pacienteDB);
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{pacienteId}")
    private ResponseEntity<?> deletePaciente(@PathVariable Long pacienteId){
        try {
           pacienteService.deletePaciente(pacienteId);
           return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception);
        }
    }
}
