package com.kashcoder.hospitalManagement.repository;

import com.kashcoder.hospitalManagement.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}