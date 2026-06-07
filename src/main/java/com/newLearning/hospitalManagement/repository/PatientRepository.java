package com.newLearning.hospitalManagement.repository;

import com.newLearning.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.newLearning.hospitalManagement.entity.Patient;
import com.newLearning.hospitalManagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository                   //with just then extending u will be able to query the database.
public interface PatientRepository extends JpaRepository<Patient, Long> {
    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate localDate, String name);

    //  "?1"this is used here to avoid sql injection attack
 @Query("select p from Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

// @Query("select p from Patient p where p.birthDate > :birthDate")
// List<Patient> findByBirtAfterDate(@Param("birthDate") LocalDate birthDate);


    @Query(value="select * from patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

    @Query(value="select * from patient", nativeQuery = true)
    List<Patient> findAll();

    //PROJECTION...
    @Query("""
       select new com.newLearning.hospitalManagement.dto.BloodGroupCountResponseEntity(
           p.bloodGroup,
           COUNT(p)
       )
       from Patient p
       group by p.bloodGroup
       """)
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

    @Transactional
    @Modifying
    @Query("update Patient p set p.name = :name where p.id= :id")
    int  updateNameWithTheId(@Param("name") String name, @Param("id") Long id);

}
