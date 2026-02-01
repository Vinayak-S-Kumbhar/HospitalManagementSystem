package com.example.hospitalManagementSystem.DTO;

import com.example.hospitalManagementSystem.entity.Patiant;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class InsurenceDto {

    private long id;

    private long insurenceNumber;

    private String provider;

    private LocalDateTime createdAt;

}
