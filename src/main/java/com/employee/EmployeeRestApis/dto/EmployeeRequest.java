package com.employee.EmployeeRestApis.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

//Specifies what data our application can receive from client
public class EmployeeRequest {

    // Did not include id - because if the client is creating an employee - the client shouldn't normally decide the
    // database id - our application/database can generate the id
    // so, this request DTO contains only what client needs to provide

    @NotBlank(message = "Name cannot be blank")
    private String name;

//    @NotBlank(message = "Dept cannot be blank")
//    private String dept;
//    Use NotBlank only for character sequences - It checks that the string is not null and has a length greater than zero.
//    It does not know how to validate a number.
//
    @NotNull(message = "Department Id can not be null")
    private Integer departmentId;

    @Positive(message = "Salary should be greater than 0")
    private int salary;

    public EmployeeRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

//    public String getDept() {
//        return dept;
//    }
//
//    public void setDept(String dept) {
//        this.dept = dept;
//    }

    public void setDepartmentId(Integer departmentId){
        this.departmentId = departmentId;
    }

    public Integer getDepartmentId(){
        return this.departmentId;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
