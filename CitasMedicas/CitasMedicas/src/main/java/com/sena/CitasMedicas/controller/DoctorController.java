package com.sena.CitasMedicas.controller;

import com.sena.CitasMedicas.dto.CitaMedicaCreateDTO;
import com.sena.CitasMedicas.dto.DoctorCreateDTO;
import com.sena.CitasMedicas.entity.Cita_Medica;
import com.sena.CitasMedicas.entity.Doctor;
import com.sena.CitasMedicas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/register")
    public ResponseEntity<?> registerDoctor(@RequestBody Doctor doctor){
        Doctor newDoctor = doctorService.registerDoctor(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(newDoctor);
    }

    @GetMapping("/list")
    private ResponseEntity <List<Doctor>> listDoctor (){
        List<Doctor> doctors = doctorService.listDoctor();
        return ResponseEntity.ok(doctors);
    }

    @PutMapping("/update/{doctorId}")
    private ResponseEntity<?> updateDoctor(@PathVariable Long doctorId, @RequestBody Doctor doctor){
        try{
            Doctor doctorDB = doctorService.updateDoctor(doctorId, doctor);
            return ResponseEntity.ok(doctorDB);
        }catch (Exception exception){
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }


    @DeleteMapping("/delete/{doctorId}")
    private ResponseEntity<?> deleteDoctor(@PathVariable Long doctorId){
        try{
            doctorService.deleteDoctor(doctorId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception);
        }
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<Doctor> registerDoctorWithDTO(@RequestBody DoctorCreateDTO doctorCreateDTO) {
        Doctor doctor = doctorService.registerDoctorWithDTO(doctorCreateDTO);
        return new ResponseEntity<>(doctor, HttpStatus.CREATED);
    }
}
