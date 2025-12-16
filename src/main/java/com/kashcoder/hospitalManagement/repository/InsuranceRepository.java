package com.kashcoder.hospitalManagement.repository;

import com.kashcoder.hospitalManagement.entities.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}