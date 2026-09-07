package com.employee.EmployeeRestApis.dto;

import jakarta.persistence.criteria.CriteriaBuilder;

//Specifies what data the client can receive from the application
public class EmployeeResponse {

    private int id;
    private String name;
    private Integer deptId;
    private int salary;

    public EmployeeResponse() {
    }

    public EmployeeResponse(int id, String name, Integer deptId, int salary) {
        this.id = id;
        this.name = name;
        this.deptId = deptId;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDept() {
        return this.deptId;
    }

    public void setDept(Integer deptId) {
        this.deptId = deptId;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
