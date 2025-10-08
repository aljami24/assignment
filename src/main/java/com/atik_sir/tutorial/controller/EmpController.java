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



    @GetMapping("/string-demo")
    public String stringDemo() {
        // এখানে আমরা নিজে ডাটা দিলাম (ডাটাবেজ থেকে নিলাম না)
        String empName = "Afzal";
        String empPhone = "01711xxxxx";
        String empDept = "IT";
        String empAddress = "Dhaka";

        // String Literal
        String title = "Employee Details:";

        // সাধারণ String (immutable)
        String nameInfo = "Name is " + empName;

        // StringBuffer (mutable + thread safe)
        StringBuffer employeeInfo = new StringBuffer();
        employeeInfo
                .append("Name: ").append(empName)
                .append(", Phone: ").append(empPhone)
                .append(", Department: ").append(empDept)
                .append(", Address: ").append(empAddress);

        // StringBuilder (mutable + fast, not thread safe)
        StringBuilder builder = new StringBuilder();
        builder.append("Phone: ").append(empPhone)
                .append(", Address: ").append(empAddress);

        // সব একসাথে return করা হলো
        return title + "\n"
                + nameInfo + "\n"
                + employeeInfo.toString() + "\n"
                + builder.toString();
    }


}