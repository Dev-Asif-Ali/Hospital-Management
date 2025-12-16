package com.kashcoder.hospitalManagement.repository;

import com.kashcoder.hospitalManagement.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}