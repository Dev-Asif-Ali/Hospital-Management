package com.kashcoder.hospitalManagement;

import com.kashcoder.hospitalManagement.entities.Patient;
import com.kashcoder.hospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.awt.print.Pageable;
import java.util.List;


@SpringBootTest
public class TestPatientRepo {

    @Autowired
    PatientRepository patientRepository;
    @Test
     public void testPatientRepo() {
        Page<Patient> patients = patientRepository.findAll(PageRequest.of(1, 2, Sort.by("lastName").descending()));
        for (Patient patient : patients) {
            System.out.println("These are the patients-------->" + patient);
        }
//    }
        Patient patient = patientRepository.findByFirstName("Ather");
        System.out.println("Patient using Derived Query : " + patient);

       Patient patient1  = patientRepository.findByLastNameJPQL("Asif");
        System.out.println("Patient using jpql : " + patient1);

        Patient patient2  = patientRepository.findByLastNameNative("Reh");
        System.out.println("Patient using Native query : " + patient2);
    }
}
