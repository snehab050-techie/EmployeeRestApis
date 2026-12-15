package com.employee.EmployeeRestApis.controller;

import com.employee.EmployeeRestApis.dto.EmployeePatchRequestDTO;
import com.employee.EmployeeRestApis.dto.EmployeeRequest;
import com.employee.EmployeeRestApis.dto.EmployeeResponse;
import com.employee.EmployeeRestApis.entity.Employee;
import com.employee.EmployeeRestApis.exception.EmployeeNotFoundException;
import com.employee.EmployeeRestApis.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {

    private final EmployeeService employeeService;

    /*public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }*/

//    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    // http://localhost:8080/employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(){

//        List<Employee> employeeList = employeeService.getAllEmployees();
//        return ResponseEntity.ok(employeeList);
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // http://localhost:8080/employees/101
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable int id){

        EmployeeResponse employee = employeeService.getEmployeeById(id);

        //No need call method here. Spring will handle the exception by throwing 404
//        if(employee == null){
////            return ResponseEntity.notFound().build();
//            this.handleEmployeeNotFoundException(new EmployeeNotFoundException(""));
//        }
        return ResponseEntity.ok(employee);
    }

    // http://localhost:8080/employees/search?department=Cooking
    /*@GetMapping("/search")
    public ResponseEntity<List<Employee>> getEmployeeByDept(@RequestParam String department){

        List<Employee> employeeList = employeeService.getEmployeeByDept(department);
        if(employeeList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeList);
    }*/

    // http://localhost:8080/employees
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest employeeRequest){

        EmployeeResponse createdEmployee = employeeService.createEmployee(employeeRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdEmployee);
    }

    // http://localhost:8080/employees/103
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployeeById(@PathVariable int id,@Valid @RequestBody Employee employee){
        EmployeeResponse updatedEmployee = employeeService.updateEmployeeById(id, employee);
        return ResponseEntity.ok(updatedEmployee);
    }

    // http://localhost:8080/employees/101
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpById(@PathVariable int id){
        employeeService.deleteEmpById(id);
        return ResponseEntity.noContent().build();
    }

    // Not recommended - as it's repetitive for other controller classes as well
    // Instead we can handle all these exceptions globally using @ControllerAdvice
    // So, We want one place to handle exceptions across the whole application.

    /*@ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String> handleEmployeeNotFoundException(EmployeeNotFoundException employeeNotFoundException){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(employeeNotFoundException.getMessage());
    }*/

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateEmployeeSalaryById(@PathVariable int id, @RequestBody EmployeeRequest employeeRequest){
        employeeService.updateEmployeeSalaryById(id, employeeRequest.getSalary());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<EmployeeResponse> patchEmployee(@PathVariable int id, @RequestBody EmployeePatchRequestDTO employeePatchRequestDTO){
        EmployeeResponse employeeResponse = employeeService.patchEmployee(id, employeePatchRequestDTO);
        return ResponseEntity.ok(employeeResponse);
    }
}
