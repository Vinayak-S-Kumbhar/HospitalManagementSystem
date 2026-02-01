package com.example.hospitalManagementSystem.controllers;

import com.example.hospitalManagementSystem.DTO.PatiantDto;
import com.example.hospitalManagementSystem.DTO.PatiantwithoutApoimentDto;
import com.example.hospitalManagementSystem.entity.Patiant;
import com.example.hospitalManagementSystem.service.PatiantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/public/patiant")
public class patiantControler {

    private final PatiantService patiantService;

    @PostMapping("/AddPatiant")
    public ResponseEntity<PatiantDto> AddPatiant(@RequestBody PatiantDto patiantDto){
        return ResponseEntity.ok(patiantService.AddPatiant(patiantDto));
    }

    @GetMapping("/")
    public ResponseEntity<List<PatiantDto>> getAllPatiant(){
        return ResponseEntity.ok(patiantService.getPatiants());
    }

    @GetMapping("/{PatiantId}")
    public ResponseEntity<PatiantDto> getPatiantById(@PathVariable Long PatiantId){
        return ResponseEntity.ok(patiantService.getPatiantById(PatiantId));
    }
    @DeleteMapping("/DeletPatiant/{PatiantId}")
    public ResponseEntity<String> DeletPatiant(@PathVariable Long PatiantId){
        patiantService.DeletPatiant(PatiantId);
        return ResponseEntity.ok("Patiant Deleted SuccessFully");
    }
    @GetMapping("/GetAllPatiantFromAbank/{Compuny}")
    public ResponseEntity<List<PatiantwithoutApoimentDto>> GetAllPatiantFromAbank(@PathVariable String Compuny){
        return ResponseEntity.ok(patiantService.getAllInsurenceFromABank(Compuny));
    }
}
