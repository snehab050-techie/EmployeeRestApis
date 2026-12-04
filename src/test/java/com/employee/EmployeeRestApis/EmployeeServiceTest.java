package com.employee.EmployeeRestApis;

import com.employee.EmployeeRestApis.dto.EmployeeRequest;
import com.employee.EmployeeRestApis.dto.EmployeeResponse;
import com.employee.EmployeeRestApis.entity.Department;
import com.employee.EmployeeRestApis.entity.Employee;
import com.employee.EmployeeRestApis.repository.DepartmentRepository;
import com.employee.EmployeeRestApis.repository.EmployeeRepoInterface;
import com.employee.EmployeeRestApis.service.EmployeeService;
import jakarta.inject.Inject;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

import java.util.Optional;


//@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

        @Mock
        private EmployeeRepoInterface employeeRepoInterface;

        @Mock
        private DepartmentRepository departmentRepository;

        @InjectMocks
        private EmployeeService employeeService;

        @Test
        void shouldReturnEmployeeById(){

            //Arrange: Create test Employee
            Department department = new Department();
            department.setId(101);
            department.setDeptName("XY");

            Employee employee = new Employee();
            employee.setId(1);
            employee.setName("Mark");
            employee.setDept(department);
            employee.setSalary(56000);

            // Tell Mockito what to return
            Mockito.when(employeeRepoInterface.findById(1))
                    .thenReturn(Optional.of(employee));

            // Act: Call actual service method
            EmployeeResponse foundEmp = employeeService.getEmployeeById(1);

            // Assert: Verify the result
            Assertions.assertNotNull(foundEmp);
            Assertions.assertEquals("Mark",foundEmp.getName());
            Assertions.assertEquals(56000,foundEmp.getSalary());

            Mockito.verify(employeeRepoInterface).findById(1);
        }

        @Test
        void shouldCreateEmployeeSuccessfully(){

        }

}
