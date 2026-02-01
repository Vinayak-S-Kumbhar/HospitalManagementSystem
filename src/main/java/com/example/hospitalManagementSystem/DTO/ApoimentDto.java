package com.example.hospitalManagementSystem.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApoimentDto {

    private long id;

    private DoctorDto doctor;

    private String Reason;

    private LocalDateTime apoimentaTime;

}
