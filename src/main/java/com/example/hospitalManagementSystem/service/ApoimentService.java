package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.DTO.ApoimentDto;
import com.example.hospitalManagementSystem.Repository.ApoimentRepository;
import com.example.hospitalManagementSystem.Repository.DoctorRepository;
import com.example.hospitalManagementSystem.Repository.PatiantRepository;
import com.example.hospitalManagementSystem.entity.Apoiment;
import com.example.hospitalManagementSystem.entity.Doctor;
import com.example.hospitalManagementSystem.entity.Patiant;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApoimentService {

    private final ApoimentRepository apoimentRepository;
    private final PatiantRepository patiantRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;


    public void createAppointment(ApoimentDto dto, Long patientId, Long doctorId) {

        Patiant patient = patiantRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        LocalDateTime newTime = dto.getApoimentaTime();

        if (newTime.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Appointment time cannot be in the past");
        }

        List<Apoiment> conflicts = apoimentRepository.findConflicting(doctorId, newTime);

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Appointment must have at least a 10-minute gap from all appointments");
        }

        Apoiment appointment = Apoiment.builder()
                .doctor(doctor)
                .patiant(patient)
                .Reason(dto.getReason())
                .apoimentaTime(newTime)
                .build();

        // Make sure lists exist on both entities
        patient.getApoiment().add(appointment);
        doctor.getApoiment().add(appointment);

        apoimentRepository.save(appointment);
    }


    public ApoimentDto ReasgineApoimentToAnotherDoctor(Long ApoimentId,Long DoctorId){
        Apoiment apoiment = apoimentRepository.findById(ApoimentId).orElseThrow(() -> new RuntimeException("Apoiment not found"));
        Doctor doctor = doctorRepository.findById(DoctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));

        Doctor doctor1 = apoiment.getDoctor();
        if(doctor1 != null){
            doctor1.getApoiment().remove(apoiment);
        }

        apoiment.setDoctor(doctor);
        doctor.getApoiment().add(apoiment);

        apoimentRepository.save(apoiment);

        return modelMapper.map(apoiment,ApoimentDto.class);
    }

    public void DeletPatiantApoiment(Long ApoimentId){

        int delet = apoimentRepository.deletApoiment(ApoimentId);
        if(delet == 0) throw new RuntimeException("apoiment Not found");
    }

    public List<ApoimentDto> getApoimentOfADoctor(Long DoctorId){
        Doctor doctor = doctorRepository
                .findById(DoctorId).orElseThrow(() -> new EntityNotFoundException("Doctor not found with this id"));

        List<Apoiment> Apoimentlist= apoimentRepository.getAllApoimentFromDoctor(DoctorId);

        return Apoimentlist.stream().map(apoiment -> modelMapper.map(apoiment,ApoimentDto.class)).toList();
    }

}






