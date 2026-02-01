package com.example.hospitalManagementSystem.Repository;

import com.example.hospitalManagementSystem.entity.Doctor;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO doctor(doctor_name,specialization,email) VALUES(:doctorName,:specialization,:email)", nativeQuery = true)
    void insertDoctor(@Param("doctorName") String doctorName,
                      @Param("specialization") String specialization,
                      @Param("email") String email);
}