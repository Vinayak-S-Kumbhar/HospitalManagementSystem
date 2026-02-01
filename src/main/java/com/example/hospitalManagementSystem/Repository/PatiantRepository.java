package com.example.hospitalManagementSystem.Repository;

import com.example.hospitalManagementSystem.entity.Patiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PatiantRepository extends JpaRepository<Patiant, Long> {

//    @Modifying
//    @Query(value = """
//        SELECT p.id,p.name, p.blood_groupe,p.age,p.gender,p.phone,
//        i.id,i.provider,i.created_at,i.insurence_number,i.patiant_id
//        ,a.id,a.patiant_id,a.doctor_id,a.apoimenta_time FROM patiant as p
//        LEFT JOIN insurence as i ON p.id = i.patiant_id
//        LEFT JOIN apoiment as a ON a.patiant_id = p.id
//   """,nativeQuery = true)
//    List<Patiant> FindAllPatiantWithRelations();


    @Modifying
    @Query("SELECT DISTINCT p FROM Patiant p LEFT JOIN FETCH p.insurence LEFT JOIN FETCH p.apoiment")
    List<Patiant> findAllPatientWithRelations();


//    @Query("""
//    SELECT DISTINCT p FROM Patiant p
//    LEFT JOIN FETCH p.insurence
//    LEFT JOIN FETCH p.apoiment
//""")
//    List<Patiant> findAllWithRelations();

    @Query(value = """
            SELECT p.id, p.name, p.age, p.phone_number, p.gender, p.blood_groupe FROM patiant AS p
            LEFT JOIN insurence AS i
            ON p.id = i.patiant_id
            WHERE i.provider = :Company
            """,nativeQuery = true)
    List<Patiant> getAllInsurenceFromABank(@Param("Company") String Company);
}