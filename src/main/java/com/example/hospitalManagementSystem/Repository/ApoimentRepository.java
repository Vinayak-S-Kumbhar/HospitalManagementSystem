package com.example.hospitalManagementSystem.Repository;

import com.example.hospitalManagementSystem.entity.Apoiment;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
public interface ApoimentRepository extends JpaRepository<Apoiment, Long> {

//    @Modifying
//    @Query("UPDATE Apoiment a SET a.doctor.id = :doctorId WHERE a.id = :apoimentId")
//    int reassignDoctor(@Param("apoimentId") Long apoimentId, @Param("doctorId") Long doctorId);

    @Modifying
    @Transactional
    @Query(value = "UPDATE apoiment SET doctor_id = :doctorId WHERE id = :apoimentId", nativeQuery = true)
    int reassignDoctor(@Param("apoimentId") Long apoimentId, @Param("doctorId") Long doctorId);


    @Modifying
    @Transactional
    @Query(value = "DELETE FROM apoiment WHERE id = :ApoimentId", nativeQuery = true)
    int deletApoiment(@Param("ApoimentId") Long ApoimentId);

    @Query(value = "select * from apoiment where doctor_id = :DoctorId order by id desc limit 1",nativeQuery = true)
    Apoiment getLastApoiment(@Param("DoctorId") Long DoctorId);

    @Query(value = "SELECT * FROM apoiment WHERE doctor_id = :DoctorId order by apoimenta_time ASC",nativeQuery = true)
    List<Apoiment> getAllApoimentFromDoctor(@Param("DoctorId") Long DoctorId);

    @Query("""
    SELECT a FROM Apoiment a
    WHERE a.doctor.id = :doctorId
      AND ABS(FUNCTION('TIMESTAMPDIFF', MINUTE, a.apoimentaTime, :newTime)) < 10
""")
    List<Apoiment> findConflicting(Long doctorId, LocalDateTime newTime);


}