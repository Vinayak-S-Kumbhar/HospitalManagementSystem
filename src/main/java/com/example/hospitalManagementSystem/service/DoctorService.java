package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.DTO.DoctorDto;
import com.example.hospitalManagementSystem.Repository.DoctorRepository;
import com.example.hospitalManagementSystem.entity.Doctor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    public List<DoctorDto> getDoctors(){
        List<Doctor> DoctorList= doctorRepository.findAll();
        return DoctorList.stream().map( doctor -> modelMapper.map(doctor,DoctorDto.class)).toList();
    }

    public String addDoctor(DoctorDto doctorDto) {

        System.out.println(doctorDto);
        doctorRepository.insertDoctor(doctorDto.getDoctorName(),doctorDto.getSpecialization(),doctorDto.getEmail());

        return "Doctor inserted successFully";
    }
}
