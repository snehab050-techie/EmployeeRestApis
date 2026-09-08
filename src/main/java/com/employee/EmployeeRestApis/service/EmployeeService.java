package com.employee.EmployeeRestApis.service;

import com.employee.EmployeeRestApis.dto.EmployeePatchRequestDTO;
import com.employee.EmployeeRestApis.dto.EmployeeRequest;
import com.employee.EmployeeRestApis.dto.EmployeeResponse;
import com.employee.EmployeeRestApis.entity.Department;
import com.employee.EmployeeRestApis.entity.Employee;
import com.employee.EmployeeRestApis.exception.EmployeeNotFoundException;
import com.employee.EmployeeRestApis.repository.DepartmentRepository;
import com.employee.EmployeeRestApis.repository.EmployeeRepoInterface;
//import com.employee.EmployeeRestApis.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    // Commented out as no longer needed for CRUD implementations - all handled by JpaRepository now
//    private final EmployeeRepository employeeRepository;
//    public EmployeeService(EmployeeRepository employeeRepository){
//        this.employeeRepository = employeeRepository;
//    }

    private final EmployeeRepoInterface employeeRepoInterface;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepoInterface employeeRepoInterface, DepartmentRepository departmentRepository){
        this.employeeRepoInterface = employeeRepoInterface;
        this.departmentRepository = departmentRepository;
    }


    // Method Get all employees
    public List<Employee> getAllEmployees(){

       /* List<Employee> emps = new ArrayList<>();
        emps.add(new Employee(101,"Sneha","IT",80000));
        emps.add(new Employee(102,"Suhas","ME",75000));
        emps.add(new Employee(103,"Janu","Cooking",67000));

        return emps;*/

//        return employeeRepository.findALl();
        return employeeRepoInterface.findAll();
    }

    // Method to fetch employee details by id
    public EmployeeResponse getEmployeeById(int id){

        /*Employee emp;

        switch (id){
            case 101:
                emp = new Employee(101,"Sneha","IT",80000);
                break;
            case 102:
                emp = new Employee(102,"Suhas","ME",75000);
                break;
            case 103:
                emp = new Employee(103,"Janu","Cooking",67000);
                break;
            default:
                emp = new Employee(0,null,null,0);
                break;
        }
        return emp;*/

//        return employeeRepository.findById(id);

/*       Employee employee = employeeRepository.findById(id);
         if(employee == null){
            throw new EmployeeNotFoundException("Employee not found with id: "+id);
         }
        return employee;*/

        Employee foundEmployee = employeeRepoInterface.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+id));
        // Load data only when needed
        /*Employee femp = employeeRepoInterface.findById(id).get();
        String dept = femp.getDept().getDeptName();*/

        EmployeeResponse employeeResponse = new EmployeeResponse();
        employeeResponse.setId(foundEmployee.getId());
        employeeResponse.setName(foundEmployee.getName());
        employeeResponse.setDept(foundEmployee.getDept().getId());
        employeeResponse.setSalary(foundEmployee.getSalary());
        return employeeResponse;
    }

    // Method to search employee by dept
    // commenting for now as don't have method implementation for findEmployeesByDept
    /*public List<Employee> getEmployeeByDept(String department){

       return employeeRepository.findEmployeesByDept(department);
    }*/

    // Method to create new employee
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest){

        // Before saving employee entity - need to set dept data as emp is dependent on dept

        Department department = departmentRepository.findById(employeeRequest.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

//        return new Employee(employee.getId(),employee.getName(),employee.getDept(),employee.getSalary());
        Employee employee = new Employee();

        employee.setName(employeeRequest.getName());
//        employee.setDept(department.getDeptName());
        employee.setDept(department);
        employee.setSalary(employeeRequest.getSalary());

//        Employee savedEmployee = employeeRepository.save(employee);
         Employee savedEmployee = employeeRepoInterface.save(employee);
        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getDept().getId(),
                savedEmployee.getSalary());
    }

    // Method to update existing employee by id
    public EmployeeResponse updateEmployeeById(int id, Employee employee){

       /* Employee emp = switch (id) {
            case 101, 102, 103 ->
                    new Employee(employee.getId(), employee.getName(), employee.getDept(), employee.getSalary());
            default -> new Employee(0, null, null, 0);
        };
        return emp.getId();*/

        /*Employee foundEmp = employeeRepository.findById(id);
        if(foundEmp == null){
            throw new EmployeeNotFoundException("Employee not found with id: "+id);
        }

        employee.setId(id);*/

        Employee foundEmployee = employeeRepoInterface.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+id));
        employee.setId(id);

//        return employeeRepository.save(employee);
        Employee updatedEmployee = employeeRepoInterface.save(employee);

        return new EmployeeResponse(
                updatedEmployee.getId(),
                updatedEmployee.getName(),
                updatedEmployee.getSalary(),
                updatedEmployee.getDept().getId()
        );
    }

    // Method to delete emp by id
    public void deleteEmpById(int id){

//        String res = "Employee deleted with id: "+id;

        /*Employee employee = employeeRepository.findById(id);
        if(employee == null){
            throw new EmployeeNotFoundException("Employee not found with id: "+id);
        }*/
        Employee em = employeeRepoInterface.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+id));
        employeeRepoInterface.deleteById(em.getId());
    }

    //using EmployeeRequest DTO class - without using @valid
    public void updateEmployeeSalaryById(int id, int salary){

        Employee employee = employeeRepoInterface.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+id));

        employee.setSalary(salary);
        employeeRepoInterface.save(employee);
    }

    // separate method for patch requests
    public EmployeeResponse patchEmployee(Integer id, EmployeePatchRequestDTO employeePatchRequestDTO){

        // 1. Find existing employee
        Employee employee = employeeRepoInterface.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: "+id));

        // 2. Update name only if it was provided in JSON (client request)
        if(employeePatchRequestDTO.getName()!=null){
            employee.setName(employeePatchRequestDTO.getName());
        }

        // 3. Update salary only if it was provided
        if(employeePatchRequestDTO.getSalary()!=null){
            employee.setSalary(employeePatchRequestDTO.getSalary());
        }

        // 4. Update department only if was provided
        if(employeePatchRequestDTO.getDeptId()!=null){

            Department department = departmentRepository.findById(employeePatchRequestDTO.getDeptId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            employee.setDept(department);
        }

        // 5. Save updated employee
        Employee savedEmployee = employeeRepoInterface.save(employee);

        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getDept().getId(),
                savedEmployee.getSalary()
        );
    }
}
