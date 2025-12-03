package com.kashcoder.hospitalManagement.repository;

import com.kashcoder.hospitalManagement.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // here we can ignore to set @ Repository as this annotation used to create
//the bean of this class but as this is an interface is does not need to be beaned
public interface PatientRepository extends JpaRepository<Patient, Long> {

}
