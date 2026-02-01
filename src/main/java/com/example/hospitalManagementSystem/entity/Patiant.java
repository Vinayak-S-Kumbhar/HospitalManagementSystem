package com.example.hospitalManagementSystem.entity;

import com.example.hospitalManagementSystem.DTO.type.BloodGroupe;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
public class Patiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BloodGroupe bloodGroupe;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private long phoneNumber;

    @OneToOne(mappedBy = "patiant", cascade = CascadeType.ALL ,orphanRemoval = true)
    @JsonIgnore
    private Insurence insurence;

    @OneToMany(mappedBy = "patiant", cascade = CascadeType.ALL)
    @ToString.Exclude
    @JsonIgnore
    private Set<Apoiment> apoiment = new HashSet<>();
}
