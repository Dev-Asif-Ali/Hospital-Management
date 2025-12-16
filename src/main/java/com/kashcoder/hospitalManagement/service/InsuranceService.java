package com.kashcoder.hospitalManagement.service;


import com.kashcoder.hospitalManagement.entities.Insurance;
import com.kashcoder.hospitalManagement.entities.Patient;
import com.kashcoder.hospitalManagement.repository.InsuranceRepository;
import com.kashcoder.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class InsuranceService {

    private final PatientRepository patientRepository;

    private final InsuranceRepository insuranceRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found with id: " + patientId));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);// for bidirectional consistency
        return patient;
    }

    @Transactional
    public Patient dissocateInsuranceToPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found with id: " + patientId));
        patient.setInsurance(null);
        return patient;
    }
}
