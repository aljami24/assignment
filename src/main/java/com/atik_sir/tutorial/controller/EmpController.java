package com.atik_sir.tutorial.controller;


import com.atik_sir.tutorial.entity.EmployeeEntity;
import com.atik_sir.tutorial.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequiredArgsConstructor
public class EmpController {
    private final EmployeeService employeeService;

    @PostMapping("/add")
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee) {
        return employeeService.save(employee);
    }

    @GetMapping("/all")
    public List<EmployeeEntity> getAllStudents() {
        return employeeService.getAll();
    }

}