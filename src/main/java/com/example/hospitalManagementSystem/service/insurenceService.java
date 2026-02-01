package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.DTO.InsurenceDto;
import com.example.hospitalManagementSystem.DTO.PatiantDto;
import com.example.hospitalManagementSystem.Repository.InsurenceRepository;
import com.example.hospitalManagementSystem.Repository.PatiantRepository;
import com.example.hospitalManagementSystem.entity.Insurence;
import com.example.hospitalManagementSystem.entity.Patiant;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class insurenceService {

    private final InsurenceRepository insurenceRepository;
    private final PatiantRepository patiantRepository;
    private final ModelMapper modelMapper;


    public InsurenceDto AsigneInsurence(InsurenceDto insurenceDto, Long PatiantId){
        Patiant patiant = patiantRepository.findById(PatiantId)
                .orElseThrow(() -> new EntityNotFoundException("Patiant not fond with this id"));

        Insurence insurence = modelMapper.map(insurenceDto,Insurence.class);
        insurence.setPatiant(patiant);
        patiant.setInsurence(insurence);

        insurenceRepository.save(insurence);
        return modelMapper.map(insurence,InsurenceDto.class);
    }

    public void DisasociateInsurence(Long PaiantId){
        Patiant patiant = patiantRepository.findById(PaiantId)
                .orElseThrow(() -> new EntityNotFoundException("Patiant not found with this id"));

        Insurence insurence = patiant.getInsurence();

        if(insurence != null){
            insurence.setPatiant(null);
            patiant.setInsurence(null);

            insurenceRepository.delete(insurence);
            patiantRepository.save(patiant);
        }
    }


}
