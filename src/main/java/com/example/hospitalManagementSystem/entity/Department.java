package com.example.hospitalManagementSystem.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String DepartmentName;

    @ManyToMany
    private Set<Doctor> doctor = new HashSet<>();


}
