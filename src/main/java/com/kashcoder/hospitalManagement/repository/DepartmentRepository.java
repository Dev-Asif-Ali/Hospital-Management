package com.kashcoder.hospitalManagement.repository;

import com.kashcoder.hospitalManagement.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}