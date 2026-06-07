package com.newLearning.hospitalManagement;

import com.newLearning.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.newLearning.hospitalManagement.entity.Patient;
import com.newLearning.hospitalManagement.entity.type.BloodGroupType;
import com.newLearning.hospitalManagement.repository.PatientRepository;
import com.newLearning.hospitalManagement.service.PatientService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void PatientTest(){
       List<Patient> patientList = patientRepository.findAll();

        System.out.println(patientList);
    }

    @Test
    public void TestTransactionMethod(){
        Patient patient  = patientService.getPatientById(1L);

       // System.out.println(p1=p2);
        System.out.println(patient);
    }

    @Test
    public void TestTransactionMethod2(){
        //this we were finding patient by id.  this was inbuilt method by JPA..
        Patient patient  = patientRepository.findById(1L).orElseThrow(()->new EntityNotFoundException("Patient Not Found"));

        //here we are finding patient by name.
       // Patient patient2  = patientRepository.findByName("Isha Patel");

       // List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1988, 3, 15),
         //       "sneha.kapoor@example.com");

//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.valueOf("A_POSITIVE"));
//
//        // List<Patient> patientList = patientRepository.findByBirtAfterDate(LocalDate.of(1997, 9, 13));
//
//
//       for(Patient p:patientList){
//           System.out.println(p);
//       }
        //System.out.println(patient2);


//        List<Patient> patientList1 = patientRepository.findAll();
//        for(Patient p:patientList1){
//            System.out.println(p);
//        }
//
//        int rowsUpdated = patientRepository.updateNameWithTheId("Arav Sharma", 1L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponseEntity:bloodGroupList){
//            System.out.println(bloodGroupCountResponseEntity);
//        }
        Page<Patient> patientList =
                patientRepository.findAllPatients(PageRequest.of(0, 5));

        for(Patient p:patientList){
            System.out.println(p);
        }


    }
}
