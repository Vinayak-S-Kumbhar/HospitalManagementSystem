package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.DTO.PatiantDto;
import com.example.hospitalManagementSystem.DTO.PatiantwithoutApoimentDto;
import com.example.hospitalManagementSystem.Repository.InsurenceRepository;
import com.example.hospitalManagementSystem.Repository.PatiantRepository;
import com.example.hospitalManagementSystem.entity.Apoiment;
import com.example.hospitalManagementSystem.entity.Insurence;
import com.example.hospitalManagementSystem.entity.Patiant;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatiantService {

    private final PatiantRepository patiantRepository;
    private final InsurenceRepository insurenceRepository;
    private final ModelMapper modelMapper;

    public PatiantDto AddPatiant(PatiantDto patiantDto){
        Patiant patiant = modelMapper.map(patiantDto,Patiant.class);

        Insurence insurence = patiant.getInsurence();

        if(insurence != null){
            insurence.setPatiant(patiant);
        }

        patiantRepository.save(patiant);
        return modelMapper.map(patiant,PatiantDto.class);
    }

    public List<PatiantDto> getPatiants() {
        return patiantRepository.findAllPatientWithRelations()
                .stream()
                .distinct()
                .map(p -> modelMapper.map(p, PatiantDto.class))
                .toList();
    }

    public PatiantDto getPatiantById(Long PatiantId){
        Patiant patiant = patiantRepository.findById(PatiantId)
                .orElseThrow(() -> new EntityNotFoundException("patiant not found with this id "));

        return modelMapper.map(patiant,PatiantDto.class);
    }

    public void DeletPatiant(Long PatiantId){
        patiantRepository.deleteById(PatiantId);
    }

    public List<PatiantwithoutApoimentDto> getAllInsurenceFromABank(String Company){
        List<Patiant> patiantList = patiantRepository.getAllInsurenceFromABank(Company);

        return patiantList.stream().map(patiant -> modelMapper.map(patiant, PatiantwithoutApoimentDto.class)).toList();
    }

}
