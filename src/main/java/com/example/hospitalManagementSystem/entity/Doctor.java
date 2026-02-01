package com.example.hospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String DoctorName;

    @Column(nullable = false)
    private String Specialization;

    @Column(nullable = false)
    private String Email;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Apoiment> apoiment = new ArrayList<>();

    @ManyToMany(mappedBy = "doctor")
    private Set<Department> department = new HashSet<>();

}