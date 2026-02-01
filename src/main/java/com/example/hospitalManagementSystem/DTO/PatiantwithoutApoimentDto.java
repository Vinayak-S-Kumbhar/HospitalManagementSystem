package com.example.hospitalManagementSystem.DTO;

import com.example.hospitalManagementSystem.DTO.type.BloodGroupe;
import lombok.Data;

import java.util.List;


@Data
public class PatiantwithoutApoimentDto {

    private long id;

    private String name;

    private BloodGroupe bloodGroupe;

    private int age;

    private String gender;

    private long phoneNumber;

    private InsurenceDto insurence;

}
