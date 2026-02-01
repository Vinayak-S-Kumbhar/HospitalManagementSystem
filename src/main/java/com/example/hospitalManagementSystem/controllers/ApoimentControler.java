package com.example.hospitalManagementSystem.controllers;

import com.example.hospitalManagementSystem.DTO.ApoimentDto;
import com.example.hospitalManagementSystem.service.ApoimentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointment")
public class ApoimentControler {

    private final ApoimentService apoimentService;

    @PostMapping("/addApoiment/{PatiantId}/{DoctorId}")
    public ResponseEntity<String> CreateApoiment(@RequestBody ApoimentDto apoimentDto,@PathVariable Long PatiantId ,@PathVariable Long DoctorId){

        apoimentService.createAppointment(apoimentDto,PatiantId,DoctorId);
        return ResponseEntity.ok("Add sucsessfully");

    }

    @PatchMapping("/ReasgineApoiment/{ApoimentId}/{DoctorId}")
    public ResponseEntity<ApoimentDto> ReasgineApoimentToAnotherDoctor(@PathVariable Long ApoimentId,@PathVariable Long DoctorId){
        return ResponseEntity.ok(apoimentService.ReasgineApoimentToAnotherDoctor(ApoimentId,DoctorId));
    }

    @DeleteMapping("/DeletApoiment/{ApoimentId}")
    public ResponseEntity<String> DeletPatiantApoiment(@PathVariable Long ApoimentId){
        apoimentService.DeletPatiantApoiment(ApoimentId);
        return ResponseEntity.ok("Apoiment Delete Successfully");
    }

    @GetMapping("/getAllApoimentsFromDoctor/{DocctorId}")
    public ResponseEntity<List<ApoimentDto>> getAllApoimentsFromDoctor(@PathVariable Long DocctorId){
        return ResponseEntity.ok(apoimentService.getApoimentOfADoctor(DocctorId));
    }

}
