package com.sena.CitasMedicas.controller;

import com.sena.CitasMedicas.dto.CitaMedicaCreateDTO;
import com.sena.CitasMedicas.entity.Cita_Medica;
import com.sena.CitasMedicas.entity.Paciente;
import com.sena.CitasMedicas.service.Cita_MedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citaMedica")
public class Cita_MedicaController {

    @Autowired
    private Cita_MedicaService citaMedicaService;

    @PostMapping("/register")
    public ResponseEntity<?> registerCitaMedica(@RequestBody Cita_Medica citaMedica) {
        Cita_Medica newcitaMedica = citaMedicaService.registerCitaMedica(citaMedica);
        return ResponseEntity.status(HttpStatus.CREATED).body(newcitaMedica);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Cita_Medica>> listCitaMedica() {
        List<Cita_Medica> citaMedicas = citaMedicaService.listCitaMedica();
        return ResponseEntity.ok(citaMedicas);
    }

    @PutMapping("/update/{citaId}")
    public ResponseEntity<?> updateCitaMedica(@PathVariable String citaId, @RequestBody Cita_Medica citaMedica) {
        try {
            Cita_Medica citaMedicaDB = citaMedicaService.updateCitaMedica(citaId, citaMedica);
            return ResponseEntity.ok(citaMedicaDB);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{citaId}")
    public ResponseEntity<?> deleteCitaMedica(@PathVariable String citaId) {
        try {
            citaMedicaService.deleteCitaMedica(citaId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception);
        }
    }

    @GetMapping("/citasMedicasPaciente/{paciente}")
    public ResponseEntity<List<Cita_Medica>> getCitaPorPaciente(@PathVariable Long paciente) {
        List<Cita_Medica> citas = citaMedicaService.getCitaPorPaciente(paciente);
        return ResponseEntity.ok(citas);
    }

    @GetMapping("/citasMedicasDoctor/{doctor}")
    public ResponseEntity<List<Cita_Medica>> getCitaPorDoctor(@PathVariable Long doctor) {
        List<Cita_Medica> citas = citaMedicaService.getCitaPorDoctor(doctor);
        return ResponseEntity.ok(citas);
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<Cita_Medica> registerCitaWithDTO(@RequestBody CitaMedicaCreateDTO citaMedicaCreateDTO) {
        Cita_Medica citaMedica = citaMedicaService.registerCitaWithDTO(citaMedicaCreateDTO);
        return new ResponseEntity<>(citaMedica, HttpStatus.CREATED);
    }
}
