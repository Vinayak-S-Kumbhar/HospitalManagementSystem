package com.example.hospitalManagementSystem.Repository;

import com.example.hospitalManagementSystem.entity.Insurence;
import com.example.hospitalManagementSystem.entity.Patiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface InsurenceRepository extends JpaRepository<Insurence, Long> {


}