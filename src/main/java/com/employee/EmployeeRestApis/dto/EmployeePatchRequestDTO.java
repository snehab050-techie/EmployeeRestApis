package com.employee.EmployeeRestApis.dto;

/*
* We already have an EmployeeRequest that we use for creating/updating employees.
But we shouldn't reuse it for PATCH.
Because our normal EmployeeRequest probably expects all the fields: with validations
* but our PATCH request should expect only one field - salary
* */
public class EmployeePatchRequestDTO {

    private String name;
    private Integer salary;
    private Integer deptId;

    public EmployeePatchRequestDTO() {
    }

    public EmployeePatchRequestDTO(String name, Integer salary, Integer deptId) {
        this.name = name;
        this.salary = salary;
        this.deptId = deptId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public Integer getDeptId() {
        return deptId;
    }

    public void setDeptId(Integer deptId) {
        this.deptId = deptId;
    }
}
