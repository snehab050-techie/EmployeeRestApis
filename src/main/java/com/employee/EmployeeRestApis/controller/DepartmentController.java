package com.employee.EmployeeRestApis.controller;

import com.employee.EmployeeRestApis.entity.Department;
import com.employee.EmployeeRestApis.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
@Slf4j
public class DepartmentController {

    private final DepartmentRepository departmentRepository;

    // commented below code - as used lombok annotation to reduce repetitive constructor creation

    /*public DepartmentController(DepartmentRepository departmentRepository){
        this.departmentRepository = departmentRepository;
    }*/

    @PostMapping
    public Department createDepartment(@RequestBody Department department){
        return departmentRepository.save(department);
    }
}
