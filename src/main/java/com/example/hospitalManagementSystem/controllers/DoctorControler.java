package com.example.hospitalManagementSystem.controllers;

import com.example.hospitalManagementSystem.DTO.DoctorDto;
import com.example.hospitalManagementSystem.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/doctor")
public class DoctorControler {
    public final DoctorService doctorService;

    @PostMapping("/add")
    public ResponseEntity<String> addDoctor(@RequestBody DoctorDto doctorDto){
        return ResponseEntity.ok(doctorService.addDoctor(doctorDto));
    }

    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorDto>> getDoctors(){
        return ResponseEntity.ok(doctorService.getDoctors());
    }

}
