package com.atik_sir.tutorial.service;

import com.atik_sir.tutorial.entity.EmployeeEntity;
import com.atik_sir.tutorial.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    public EmployeeEntity save(EmployeeEntity employeeEntity) {
        return  employeeRepo.save(employeeEntity);
    }

    public List<EmployeeEntity> getAll() {
        return employeeRepo.findAll();
    }

}