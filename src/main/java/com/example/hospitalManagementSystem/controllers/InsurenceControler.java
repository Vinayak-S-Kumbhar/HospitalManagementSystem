package com.example.hospitalManagementSystem.controllers;

import com.example.hospitalManagementSystem.DTO.InsurenceDto;
import com.example.hospitalManagementSystem.service.insurenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/insurence")
public class InsurenceControler {

    private final insurenceService insurenceService;

    @PostMapping("/AsgineInsurence/{PatiantId}")
    public ResponseEntity<InsurenceDto> AsigneInsurenceToPatiant(@RequestBody InsurenceDto insurenceDto, @PathVariable Long PatiantId){
        return ResponseEntity.ok(insurenceService.AsigneInsurence(insurenceDto,PatiantId));
    }

    @DeleteMapping("/DesasociateInsurence/{PatinatId}")
    public ResponseEntity<String> DesasociateInsurence(@PathVariable Long PatinatId){
        insurenceService.DisasociateInsurence(PatinatId);
        return ResponseEntity.ok("Desasociate insurence Successfully");
    }


}
