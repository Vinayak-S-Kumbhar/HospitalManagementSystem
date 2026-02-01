package com.example.hospitalManagementSystem.DTO;

import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class DoctorDto {

    private long id;

    private String DoctorName;

    private String Specialization;

    private String Email;

    private List<Long> apoimentId;

    private Set<Long> DepartmentId;
}
