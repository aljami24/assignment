package com.atik_sir.tutorial.repository;

import com.atik_sir.tutorial.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Long> {
}
