package com.kashcoder.hospitalManagement;

import com.kashcoder.hospitalManagement.entities.Patient;
import com.kashcoder.hospitalManagement.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class TestPatientRepo {

    @Autowired
    PatientRepository patientRepository;
    @Test
     public void testPatientRepo(){
        List<Patient> patients = patientRepository.findAll();
        System.out.println(patients);
    }
}
