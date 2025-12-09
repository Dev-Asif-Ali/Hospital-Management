package com.kashcoder.hospitalManagement;

import com.kashcoder.hospitalManagement.entities.Patient;
import com.kashcoder.hospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class TestPatientRepo {

    @Autowired
    PatientRepository patientRepository;
    @Test
     public void testPatientRepo() {
//        List<Patient> patients = patientRepository.findAll();
//
//        System.out.println("Patient list : " + patients);
//    }
        Patient patient = patientRepository.findByFirstName("Ather");
        System.out.println("Patient using Derived Query : " + patient);

       Patient patient1  = patientRepository.findByLastNameJPQL("Asif");
        System.out.println("Patient using jpql : " + patient1);

        Patient patient2  = patientRepository.findByLastNameNative("Reh");
        System.out.println("Patient using Native query : " + patient2);
    }
}
